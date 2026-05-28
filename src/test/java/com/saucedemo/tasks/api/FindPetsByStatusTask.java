package com.saucedemo.tasks.api;

import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Get;

import java.util.List;

import static com.saucedemo.endpoints.PetstoreEndpoints.PET_BY_STATUS;
import static com.saucedemo.utils.Environments.getVariable;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.equalTo;

public class FindPetsByStatusTask implements Task {

    private final int expectedPetId;
    private final String status;

    public FindPetsByStatusTask(int expectedPetId, String status) {
        this.expectedPetId = expectedPetId;
        this.status = status;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.whoCan(CallAnApi.at(getVariable("BASE_URL")));

        actor.attemptsTo(
                Get.resource(String.format(PET_BY_STATUS, status))
                        .with(request -> request
                                .header("Content-Type", "application/json")
                                .log().all())
        );

        Response response = SerenityRest.lastResponse();
        response.prettyPrint();

        List<Integer> petIds = response.jsonPath().getList("id");
        List<String> statuses = response.jsonPath().getList("status");

        assertThat(response.statusCode(), equalTo(200));
        assertThat(petIds, hasItem(expectedPetId));
        assertThat(statuses, everyItem(equalTo(status)));
    }

    public static FindPetsByStatusTask withData(int expectedPetId, String status) {
        return Tasks.instrumented(FindPetsByStatusTask.class, expectedPetId, status);
    }
}
