package com.mycompany.quizquest;

import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author campossi
 */
public class Repositorio {
    
    private final Map<String, String> atividades = new HashMap<>();

    public void guardarAtividade(String activityID) { //verificar pq instancia n ta a devolver

        atividades.put(activityID, "Preparada");

        System.out.println(
            "Atividade registada: " + activityID
        );
    }

    public boolean existeAtividade(String activityID) {
        return atividades.containsKey(activityID);
    }
    public String obterEstado(String activityID) {
        return atividades.get(activityID);
    }
    
      public void guardarDados() {
        System.out.println("Dados guardados");
    }
}
