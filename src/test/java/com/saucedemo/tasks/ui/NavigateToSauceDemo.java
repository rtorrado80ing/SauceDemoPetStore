package com.saucedemo.tasks.ui;

import com.saucedemo.utils.Environments;               // ✅ Clase utilitaria para leer serenity.properties
import net.serenitybdd.screenplay.Actor;              // Actor del patrón Screenplay
import net.serenitybdd.screenplay.Task;               // Interfaz de Task en Screenplay
import net.serenitybdd.screenplay.actions.Open;       // Acción para abrir una URL


public class NavigateToSauceDemo implements Task {


    private static final String SAUCEDEMO_URL = Environments.getVariable("webdriver.base.url");


    public static NavigateToSauceDemo page() {
        return new NavigateToSauceDemo();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(Open.url(SAUCEDEMO_URL));
    }
}
