package com.mycompany.quizquest;

/**
 *
 * @author campossi
 */
public class Analytics {
    
    public void gerarAnalytics(){
        System.out.println("Analíticas criadas");
    }
    
    public String listaAnalytics(){
      return """
            {
                "qualAnalytics": [],
                "quantAnalytics": [
                    {"name": "Pontuação final (%)", "type": "integer"},
                    {"name": "Respostas corretas", "type": "integer"},
                    {"name": "Respostas incorretas", "type": "integer"},
                    {"name": "Tempo de realização (segundos)", "type": "integer"},
                    {"name": "Número de tentativas", "type": "integer"},
                    {"name": "Atividade concluída", "type": "boolean"}
                ]
            }
            """;  
    }
    
     public String obterResultados(String activityID) {

        if (!"quiz001".equals(activityID)) {
            return "[]";
        }

        return """
            [
                {
                    "inveniraStdID": "1001",
                    "quantAnalytics": [
                        {"name": "Pontuação final (%)", "type": "integer", "value": 85},
                        {"name": "Respostas corretas", "type": "integer", "value": 17},
                        {"name": "Respostas incorretas", "type": "integer", "value": 3},
                        {"name": "Tempo decorrido (segundos)", "type": "integer", "value": 1210},
                        {"name": "Número de tentativas", "type": "integer", "value": 1},
                        {"name": "Atividade concluída", "type": "boolean", "value": true}
                    ],
                    "qualAnalytics": []
                }
            ]
            """;
    }
}
