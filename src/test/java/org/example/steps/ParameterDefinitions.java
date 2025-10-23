package org.example.steps;

import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class ParameterDefinitions {

    /**
     * Prepara el Escenario antes de que inicie cada Escenario (Scenario).
     * Usa OnlineCast para gestionar a los Actores.
     */
    @Before
    public void setTheStage() {
        // Inicializa el Stage. Usamos OnlineCast para actores que interactúan con una UI.
        OnStage.setTheStage(new OnlineCast());
    }

    /**
     * Define el tipo de parámetro "{Actor}" para Cucumber.
     * Captura cualquier texto (.*) del paso Gherkin y lo usa como nombre.
     */
    @ParameterType(".*")
    public Actor actor(String actorName) {
        // Serenity busca o crea al Actor con el nombre capturado
        return OnStage.theActorCalled(actorName);
    }
}

