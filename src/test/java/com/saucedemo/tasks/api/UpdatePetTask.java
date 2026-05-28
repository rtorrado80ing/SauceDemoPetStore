package com.saucedemo.tasks.api;

import com.saucedemo.entities.PetEntity;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Put;
import org.apache.http.HttpHeaders;

import static com.saucedemo.endpoints.PetstoreEndpoints.PET;
import static com.saucedemo.utils.Environments.getVariable;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class UpdatePetTask implements Task {

    private final int id;
    private final String name;
    private final String status;

    public UpdatePetTask(int id, String name, String status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.whoCan(CallAnApi.at(getVariable("BASE_URL")));

        actor.attemptsTo(
                Put.to(PET).with(request -> request
                        .header(HttpHeaders.CONTENT_TYPE, "application/json")
                        .log().all()
                        .body(PetEntity.createBody(id, name, status).toString()))
        );

        Response response = SerenityRest.lastResponse();
        response.prettyPrint();

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.jsonPath().getInt("id"), equalTo(id));
        assertThat(response.jsonPath().getString("name"), equalTo(name));
        assertThat(response.jsonPath().getString("status"), equalTo(status));
    }

    public static UpdatePetTask withData(int id, String name, String status) {
        return Tasks.instrumented(UpdatePetTask.class, id, name, status);
    }
}
