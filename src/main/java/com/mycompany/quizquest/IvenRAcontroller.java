package com.mycompany.quizquest;

//NÃO MEXER
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpsExchange;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.net.InetSocketAddress;

/**
 *
 * @author campossi
 */
public class IvenRAcontroller {
    
    public static void iniciarServidor() throws IOException{
        
        String portaAmbiente = System.getenv("PORT");

        int porta = portaAmbiente == null
                ? 10000
                : Integer.parseInt(portaAmbiente);
        HttpServer servidor = HttpServer.create(new InetSocketAddress("0.0.0.0", porta), 0);     
     
        servidor.createContext("/config", pedido -> {

            String resposta = """
    <h2>Configuracao QuizQuest</h2>

    <label>Tema:</label>
    <select name="theme">
        <option value="Kubernetes">Kubernetes</option>
        <option value="Database">Bases de Dados</option>
    </select>

    <br><br>

    <label>Dificuldade:</label>
    <select name="difficulty">
        <option value="Easy">Facil</option>
        <option value="Medium">Media</option>
        <option value="Hard">Dificil</option>
    </select>

    <br><br>

    <label>Numero de perguntas:</label>
    <input type="number" name="numberQuestions" value="20">

    <br><br>

    <label>Tempo limite (minutos):</label>
    <input type="number" name="timeLimit" value="30">

    <br><br>

    <label>Pontuacao minima (%):</label>
    <input type="number" name="passingScore" value="60">

    <br><br>

    <label>Permitir repeticao:</label>
    <select name="allowRetry">
        <option value="true">Sim</option>
        <option value="false">Nao</option>
    </select>
    """;

            byte[] dados = resposta.getBytes(StandardCharsets.UTF_8);
            pedido.getResponseHeaders().set(
                    "Content-Type", "text/html; charset=UTF-8");
            pedido.sendResponseHeaders(200, dados.length);

            try (var saida = pedido.getResponseBody()) {
                saida.write(dados);
         }
     });
      servidor.createContext("/json_params", pedido -> {

            QuizFacade facade = new QuizFacade();
            String resposta = facade.obterParametros();

            byte[] dados = resposta.getBytes(StandardCharsets.UTF_8);
            pedido.getResponseHeaders().set(
                    "Content-Type", "application/json; charset=UTF-8");
            pedido.sendResponseHeaders(200, dados.length);

            try (var saida = pedido.getResponseBody()) {
                saida.write(dados);
            }
        });
        servidor.createContext("/analytics_list", pedido -> {

            QuizFacade facade = new QuizFacade();
            String resposta = facade.obterListaAnalytics();

            byte[] dados = resposta.getBytes(StandardCharsets.UTF_8);
            pedido.getResponseHeaders().set(
                    "Content-Type", "application/json; charset=UTF-8");
            pedido.sendResponseHeaders(200, dados.length);

            try (var saida = pedido.getResponseBody()) {
                saida.write(dados);
            }
        });
           
        servidor.createContext("/deploy", pedido -> {

            String query = pedido.getRequestURI().getQuery();
            String activityID = "";
         
            if (query != null && query.startsWith("activityID=")) {
            activityID = query.substring(11);
            }

            if (activityID.isEmpty()) {
            String erro = "activityID obrigatorio";

            byte[] dados = erro.getBytes(StandardCharsets.UTF_8);
            pedido.sendResponseHeaders(400, dados.length);

            try (var saida = pedido.getResponseBody()) {
            saida.write(dados);
        }
        return;
    }

    QuizFacade facade = new QuizFacade();

    String caminho = facade.prepararAtividade(activityID);
    String resposta = "https://quizquest-phbp.onrender.com" + caminho;

    byte[] dados = resposta.getBytes(StandardCharsets.UTF_8);
    pedido.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
    pedido.sendResponseHeaders(200, dados.length);

    try (var saida = pedido.getResponseBody()) {
        saida.write(dados);
    }
}); 
        
    servidor.createContext("/analytics", pedido -> {

        if (!pedido.getRequestMethod().equals("POST")) {
            pedido.sendResponseHeaders(405, -1);
            pedido.close();
                return;  
       }
        String body = new String(pedido.getRequestBody().readAllBytes(),StandardCharsets.UTF_8);
        String activityID = body.replaceAll(".*\"activityID\"\\s*:\\s*\"([^\"]+)\".*", "$1");

        QuizFacade facade = new QuizFacade();
        String resposta = facade.consultarAnalytics(activityID);

        byte[] dados = resposta.getBytes(StandardCharsets.UTF_8);
        pedido.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        pedido.sendResponseHeaders(200, dados.length);

        try (var saida = pedido.getResponseBody()) {saida.write(dados);}
        });
     servidor.start();
     System.out.println("O servidor iniciou");
     System.out.println("QuizQuest iniciado na porta " + porta);
    }
}
