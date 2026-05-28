package com.saucedemo.stepdefinitions.api;

import com.saucedemo.tasks.api.AddOrderTask;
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

public class CrearOrdenPetstoreStepDefinitions {

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el actor quiere crear una orden en Petstore")
    public void queElActorQuiereCrearUnaOrden() {
        theActorCalled("QA Tester");
    }

    @Cuando("envía los datos de la orden correctamente")
    public void enviaLosDatosDeLaOrden() {
        int petId = 0;
        String shipDate = "2023-02-02T20:55:54.126Z";
        String status = "placed";
        boolean complete = true;

        OnStage.theActorInTheSpotlight().attemptsTo(
                AddOrderTask.withParams(petId, shipDate, status, complete)
        );
    }

    @Entonces("la respuesta debe ser exitosa con código {int}")
    public void laRespuestaDebeSerExitosa(int statusCodeEsperado) {
        int actual = SerenityRest.lastResponse().statusCode();
        assertThat(actual, equalTo(statusCodeEsperado));
    }
}
