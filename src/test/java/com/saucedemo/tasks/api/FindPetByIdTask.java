package com.saucedemo.tasks.api;

import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Get;

import static com.saucedemo.endpoints.PetstoreEndpoints.PET_BY_ID;
import static com.saucedemo.utils.Environments.getVariable;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class FindPetByIdTask implements Task {

    private final int id;
    private final String expectedName;
    private final String expectedStatus;

    public FindPetByIdTask(int id, String expectedName, String expectedStatus) {
        this.id = id;
        this.expectedName = expectedName;
        this.expectedStatus = expectedStatus;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.whoCan(CallAnApi.at(getVariable("BASE_URL")));

        actor.attemptsTo(
                Get.resource(String.format(PET_BY_ID, id))
                        .with(request -> request
                                .header("Content-Type", "application/json")
                                .log().all())
        );

        Response response = SerenityRest.lastResponse();
        response.prettyPrint();

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.jsonPath().getInt("id"), equalTo(id));
        assertThat(response.jsonPath().getString("name"), equalTo(expectedName));
        assertThat(response.jsonPath().getString("status"), equalTo(expectedStatus));
    }

    public static FindPetByIdTask withData(int id, String expectedName, String expectedStatus) {
        return Tasks.instrumented(FindPetByIdTask.class, id, expectedName, expectedStatus);
    }
}
