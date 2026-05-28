package com.saucedemo.interactions;

import com.saucedemo.pages.LoginPage;                 // Page Object: contiene los localizadores de los campos y botones de login
import net.serenitybdd.screenplay.Actor;              // Representa al actor (usuario) que ejecuta acciones en el escenario
import net.serenitybdd.screenplay.Interaction;        // Contrato que define una "Interacción" atómica en Screenplay
import net.serenitybdd.screenplay.actions.Click;      // Acción de hacer clic sobre un elemento
import net.serenitybdd.screenplay.actions.Enter;      // Acción de digitar texto en un campo


public class LoginI implements Interaction {

    private final String username;
    private final String password;


    public LoginI(String username, String password) {
        this.username = username;
        this.password = password;
    }


    public static LoginI with(String username, String password) {
        return new LoginI(username, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(username).into(LoginPage.USERNAME_FIELD),
                Enter.theValue(password).into(LoginPage.PASSWORD_FIELD),
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }
}
