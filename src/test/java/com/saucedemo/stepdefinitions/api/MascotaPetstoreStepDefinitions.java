package com.saucedemo.stepdefinitions.api;

import com.saucedemo.tasks.api.AddPetTask;
import com.saucedemo.tasks.api.FindPetByIdTask;
import com.saucedemo.tasks.api.FindPetsByStatusTask;
import com.saucedemo.tasks.api.UpdatePetTask;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class MascotaPetstoreStepDefinitions {

    private int petId;
    private String petName;
    private String petStatus;

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el actor prepara una mascota con id {int}, nombre {string} y estatus {string}")
    public void queElActorPreparaUnaMascota(Integer id, String name, String status) {
        theActorCalled("QA Tester");
        this.petId = id;
        this.petName = name;
        this.petStatus = status;
    }

    @Cuando("anade la mascota a la tienda")
    public void anadeLaMascotaALaTienda() {
        theActorInTheSpotlight().attemptsTo(
                AddPetTask.withData(petId, petName, petStatus)
        );
    }

    @Entonces("la mascota debe quedar registrada con codigo {int}")
    public void laMascotaDebeQuedarRegistradaConCodigo(Integer expectedStatusCode) {
        assertThat(SerenityRest.lastResponse().statusCode(), equalTo(expectedStatusCode));
        assertThat(SerenityRest.lastResponse().jsonPath().getInt("id"), equalTo(petId));
        assertThat(SerenityRest.lastResponse().jsonPath().getString("name"), equalTo(petName));
        assertThat(SerenityRest.lastResponse().jsonPath().getString("status"), equalTo(petStatus));
    }

    @Cuando("consulta la mascota ingresada por id")
    public void consultaLaMascotaIngresadaPorId() {
        theActorInTheSpotlight().attemptsTo(
                FindPetByIdTask.withData(petId, petName, petStatus)
        );
    }

    @Entonces("la respuesta debe corresponder a la mascota ingresada")
    public void laRespuestaDebeCorresponderALaMascotaIngresada() {
        assertThat(SerenityRest.lastResponse().jsonPath().getInt("id"), equalTo(petId));
        assertThat(SerenityRest.lastResponse().jsonPath().getString("name"), equalTo(petName));
        assertThat(SerenityRest.lastResponse().jsonPath().getString("status"), equalTo(petStatus));
    }

    @Cuando("actualiza el nombre de la mascota a {string} y el estatus a {string}")
    public void actualizaElNombreYElEstatus(String newName, String newStatus) {
        this.petName = newName;
        this.petStatus = newStatus;

        theActorInTheSpotlight().attemptsTo(
                UpdatePetTask.withData(petId, petName, petStatus)
        );
    }

    @Entonces("la mascota debe quedar modificada con codigo {int}")
    public void laMascotaDebeQuedarModificadaConCodigo(Integer expectedStatusCode) {
        assertThat(SerenityRest.lastResponse().statusCode(), equalTo(expectedStatusCode));
        assertThat(SerenityRest.lastResponse().jsonPath().getInt("id"), equalTo(petId));
        assertThat(SerenityRest.lastResponse().jsonPath().getString("name"), equalTo(petName));
        assertThat(SerenityRest.lastResponse().jsonPath().getString("status"), equalTo(petStatus));
    }

    @Cuando("consulta la mascota modificada por estatus")
    public void consultaLaMascotaModificadaPorEstatus() {
        theActorInTheSpotlight().attemptsTo(
                FindPetsByStatusTask.withData(petId, petStatus)
        );
    }

    @Entonces("la busqueda por estatus debe incluir la mascota modificada")
    public void laBusquedaPorEstatusDebeIncluirLaMascotaModificada() {
        assertThat(SerenityRest.lastResponse().statusCode(), equalTo(200));
    }
}
