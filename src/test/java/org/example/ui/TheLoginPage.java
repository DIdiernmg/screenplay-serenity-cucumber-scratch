package org.example.ui; // Nuevo paquete para los elementos de UI

import net.serenitybdd.screenplay.targets.Target;

/**
 * Define los elementos (Targets) de la página de Login de OrangeHRM.
 * Los Targets representan dónde debe interactuar el Actor.
 */
public class TheLoginPage {

    // URL de la página de login de OrangeHRM
    public static final String URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    // Campo de nombre de usuario: input[@name='username']
    public static final Target USERNAME_FIELD = Target.the("username field")
            .locatedBy("//input[@name='username']"); // Selector por XPath

    // Campo de contraseña: input[@name='password']
    public static final Target PASSWORD_FIELD = Target.the("password field")
            .locatedBy("//input[@name='password']"); // Selector por XPath

    // Botón de Login: button[@type='submit']
    public static final Target LOGIN_BUTTON = Target.the("Login button")
            .locatedBy("//button[@type='submit']"); // Selector por XPath
}
