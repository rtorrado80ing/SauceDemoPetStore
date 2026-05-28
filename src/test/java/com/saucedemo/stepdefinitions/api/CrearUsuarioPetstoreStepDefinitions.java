package com.saucedemo.stepdefinitions.api;

import com.saucedemo.tasks.api.AddUserPetstoreTask;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class CrearUsuarioPetstoreStepDefinitions {


    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }


    @Dado("que el actor puede llamar a la API de Petstore")
    public void queElActorPuedeLlamarALaApiDePetstore() {
        theActorCalled("QA Tester");
    }


    @Cuando("crea un usuario con datos válidos")
    public void creaUnUsuarioConDatosValidos() {
        int id = 0;
        String username = "randy1996";
        String firstName = "Randy";
        String lastName = "Guerra";
        String email = "r.g.10.randy@gmail.com";
        String password = "Guerra1996";
        int userStatus = 7;

        OnStage.theActorInTheSpotlight().attemptsTo(
                AddUserPetstoreTask.withParams(id, username, firstName, lastName,
                        email, password, userStatus)
        );
    }


    @Entonces("la respuesta debe tener el código 200")
    public void laRespuestaDebeTenerCodigo200() {
        int statusCode = SerenityRest.lastResponse().statusCode();
        assertThat("El código de respuesta es: ", statusCode, equalTo(200));
    }
}
