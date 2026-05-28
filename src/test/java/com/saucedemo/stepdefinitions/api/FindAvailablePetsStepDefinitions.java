package com.saucedemo.stepdefinitions.api;

import com.saucedemo.tasks.api.FindAvailablePetsTask;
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


public class FindAvailablePetsStepDefinitions {


    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }


    @Dado("que el actor esta autorizado para consultar mascotas disponibles")
    public void queElActorEstaAutorizadoParaConsultarMascotasDisponibles() {
        theActorCalled("QA Tester");
    }


    @Cuando("consulta las mascotas con estado available")
    public void consultaLasMascotasConEstadoAvailable() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                FindAvailablePetsTask.fromApi()
        );
    }


    @Entonces("la respuesta de mascotas debe tener código {int}")
    public void laRespuestaDeMascotasDebeTenerCodigo(Integer codigoEsperado) {
        int actual = SerenityRest.lastResponse().statusCode();
        assertThat("Código HTTP inesperado", actual, equalTo(codigoEsperado));
    }
}
