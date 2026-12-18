package com.mycompany.quizquest;

/**
 *
 * @author campossi
 */
public class QuizFactory {
    
    public Quiz criarQuiz(String tema) {

        switch (tema) {

            case "Kubernetes":
                return new KubernetesQuiz();

            case "Database":
                return new DatabaseQuiz();

            default:
                throw new IllegalArgumentException(
                        "Tema não reconhecido: " + tema
                );
        }
    }
    
}
