package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.example.ui.TheLoginPage;
import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Tarea (Task): Implementa la acción de iniciar sesión.
 * Esta Tarea agrupa las Interacciones de escribir y hacer clic.
 */
public class LoginTask implements Task {

    private final String username;
    private final String password;

    // Constructor para recibir las credenciales
    public LoginTask(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Método estático para usar la Tarea en los Step Definitions (la forma "instrumented")
    public static LoginTask withCredentials(String username, String password) {
        return instrumented(LoginTask.class, username, password);
    }

    // Lógica que el Actor intenta realizar
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // Escribe el nombre de usuario ('Admin')
                Enter.theValue(username).into(TheLoginPage.USERNAME_FIELD),

                // Escribe la contraseña ('admin123')
                Enter.theValue(password).into(TheLoginPage.PASSWORD_FIELD),

                // Hace clic en el botón de Login
                Click.on(TheLoginPage.LOGIN_BUTTON)
        );
    }
}
