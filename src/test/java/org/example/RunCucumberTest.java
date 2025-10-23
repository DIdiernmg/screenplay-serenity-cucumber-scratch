package org.example;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;

// 1. CRUCIAL: Usar net.serenitybdd.cucumber.CucumberWithSerenity
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        // 2. Apunta al directorio de tus features (el default es src/test/resources/features)
        features = "src/test/resources/features",

        // 3. Apunta al paquete de tus Step Definitions
        // NOTA: Si tus steps están en org.example.steps, asegúrate de que esa carpeta esté visible para Cucumber
        glue = "org.example.steps",

        // 4. Configuración de plugins (Opcional, pero útil para reportes adicionales)
        plugin = {"pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json"}
)
public class RunCucumberTest {
    // Runner de Serenity BDD para la ejecución de pruebas Cucumber.
    // La configuración se gestiona a través de las anotaciones.
}
