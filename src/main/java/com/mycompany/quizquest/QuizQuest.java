package com.mycompany.quizquest;

public class QuizQuest {

    public static void main(String[] args) {
        System.out.println("Novo Quiz");
        
        ConfigManager config = new ConfigManager();
        Analytics analisar = new Analytics();
        Repositorio repo = new Repositorio();
        
        config.loadConnfig();
        analisar.gerarAnalytics();
        repo.gaurdardados();
    }

}
