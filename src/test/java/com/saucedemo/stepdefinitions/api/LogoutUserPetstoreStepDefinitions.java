package com.saucedemo.stepdefinitions.api;


import com.saucedemo.tasks.api.LogoutUserPetstoreTask;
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

public class LogoutUserPetstoreStepDefinitions {

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el actor está autenticado en la API de Petstore")
    public void queElActorEstaAutenticado() {
        theActorCalled("QA Tester");
    }

    @Cuando("solicita cerrar sesión")
    public void solicitaCerrarSesion() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                LogoutUserPetstoreTask.fromApi()
        );
    }

    @Entonces("la respuesta del cierre debe tener código {int}")
    public void laRespuestaDebeTenerCodigo(int codigoEsperado) {
        assertThat(SerenityRest.lastResponse().statusCode(), equalTo(codigoEsperado));
    }
}
