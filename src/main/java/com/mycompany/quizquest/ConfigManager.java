package com.mycompany.quizquest;

/**
 *
 * @author campossi
 */
public class ConfigManager {
    
      public void loadConnfig(){
        System.out.println("Configuração pronta");
    }

   public String Parametros(){
    
    return """
            [
                {"name": "theme", "type": "text/plain"},
                {"name": "difficulty", "type": "text/plain"},
                {"name": "numberQuestions", "type": "text/plain"},
                {"name": "timeLimit", "type": "text/plain"},
                {"name": "passingScore", "type": "text/plain"},
                {"name": "allowRetry", "type": "text/plain"}
            ]
            """;
    } 

}

