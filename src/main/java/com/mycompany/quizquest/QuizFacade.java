*/
package com.mycompany.quizquest;

/**
 *
 * @author campossi
 */
public class QuizFacade {
    
    private ConfigManager config;
    private QuizFactory fabricar;
    private Analytics analise;
    private Repositorio repo;
    
    public QuizFacade(){
        
        config = new ConfigManager();
        fabricar = new QuizFactory();
        analise = new Analytics();
        repo = new Repositorio();
    }
    
    public void iniciarAtividade(String tema){
        
        config.loadConnfig();
        Quiz quiz = fabricar.criarQuiz(tema);
        quiz.iniciar();
        
        analise.gerarAnalytics();
        
        repo.guardarDados();
    }
     public String obterParametros() {
        return config.Parametros();
    }
    public String obterListaAnalytics() {
        return analise.listaAnalytics();
    }
    
     public String prepararAtividade(String activityID) {

        if (activityID == null || activityID.isBlank()) {
            throw new IllegalArgumentException(
                "É necessário verificar a atividade"
           );
        }
        if (!repo.existeAtividade(activityID)) {
            repo.guardarAtividade(activityID);
        }
        return "/atividade?id=" + activityID;
    }
     
      public String consultarAnalytics(String activityID) {
        return analise.obterResultados(activityID);
    }
}
