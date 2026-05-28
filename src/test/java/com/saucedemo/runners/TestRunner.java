package com.saucedemo.runners;


import io.cucumber.junit.CucumberOptions;             // Anotación para configurar Cucumber (features, glue, reportes, tags, etc.)
import net.serenitybdd.cucumber.CucumberWithSerenity; // Runner especial de Serenity que envuelve Cucumber
import org.junit.runner.RunWith;                      // Anotación JUnit para definir el runner de la clase


@RunWith(CucumberWithSerenity.class) // Indica a JUnit que use Serenity como runner para Cucumber
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.saucedemo.stepdefinitions",
        plugin = {"pretty", "rerun:target/rerunBack.txt"},
        tags = "@shopping"
)
public class TestRunner {

}
