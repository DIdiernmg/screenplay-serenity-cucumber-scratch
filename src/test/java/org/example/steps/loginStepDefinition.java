package org.example.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor; // Este import es el que necesitas
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.OpenUrl;
import net.serenitybdd.screenplay.actors.OnStage;
import org.example.tasks.LoginTask;
import org.example.ui.TheLoginPage;

/**
 * Define los pasos de Gherkin para el proceso de login.
 * El método @Given recibe el objeto Actor (ej: Didier) gracias
 * a la clase ParameterDefinitions.
 */

/**
 * Define los pasos de Gherkin para el proceso de login.
 * El método @Given recibe el objeto Actor (ej: Didier) gracias
 * a la clase ParameterDefinitions.
 */
public class loginStepDefinition {
    // Es crucial que este método reciba el objeto Actor como parámetro
    @Given("{actor} is on the login page")
    public void actorIsOnTheLoginPage(Actor actor) {
        actor.attemptsTo(
                Open.url(TheLoginPage.URL) // Abre la página de OrangeHRM
        );
    }

    // Paso 2: When - Realizar la Tarea de Login
    // Solución al error: El método no recibe parámetros de Gherkin
    @When("the user enters valid credentials")
    public void theUserEntersValidCredentials() {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(
                LoginTask.withCredentials("Admin", "admin123") // Ejecuta la Tarea
        );
    }


    @Then("the user should be redirected to the dashboard")
    public void theUserShouldBeRedirectedToTheDashboard() {
        System.out.println("Paso Then pendiente: se necesita la Pregunta (Question) para validar.");
        // Aquí vendrá una Pregunta (Question) de Screenplay.
    }

    @And("the user sees a welcome message")
    public void theUserSeesAWelcomeMessage() {
        System.out.println("Paso And pendiente: se necesita la Pregunta (Question) para validar.");
        // Aquí vendrá otra Pregunta (Question) para validar el mensaje de bienvenida.
    }
}
