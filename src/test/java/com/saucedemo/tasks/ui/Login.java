package com.saucedemo.tasks.ui;
// Paquete de tareas: aquí se definen las acciones de alto nivel que un Actor puede realizar.

/* ---------------------------------------------------------------------------
   Imports necesarios
--------------------------------------------------------------------------- */
// Page Object con los localizadores de la página de login

import com.saucedemo.interactions.LoginI;
import com.saucedemo.utils.Environments;
import net.serenitybdd.screenplay.Actor;             // Representa al usuario/actor en las pruebas
import net.serenitybdd.screenplay.Task;              // Interfaz que define una Tarea en Screenplay



public class Login implements Task {

    private final String username;
    private final String password;


    private Login(String username, String password) {
        this.username = username;
        this.password = password;
    }


    public static Login withCredentials(String username, String password) {
        return new Login(username, password);
    }

    public static Login withDefaultCredentials() {
        return new Login(Environments.getVariable("sauceDemo.username"), Environments.getVariable("sauceDemo.password"));
    }


    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                LoginI.with(username,password)
        );
    }
}
