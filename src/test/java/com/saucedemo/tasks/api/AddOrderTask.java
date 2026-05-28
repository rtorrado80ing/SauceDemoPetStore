package com.saucedemo.tasks.api;

import com.saucedemo.entities.AddOrderEntity;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Post;

import static com.saucedemo.endpoints.PetstoreEndpoints.BASE_URL;
import static com.saucedemo.endpoints.PetstoreEndpoints.CREATE_ORDER;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class AddOrderTask implements Task {

    private final int petId;
    private final String shipDate;
    private final String status;
    private final boolean complete;

    public AddOrderTask(int petId, String shipDate, String status, boolean complete) {
        this.petId = petId;
        this.shipDate = shipDate;
        this.status = status;
        this.complete = complete;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        theActorInTheSpotlight().whoCan(CallAnApi.at(BASE_URL));

        actor.attemptsTo(
                Post.to(CREATE_ORDER).with(
                        request -> request
                                .header("Content-Type", "application/json")
                                .log().all()
                                .body(AddOrderEntity.createBody(petId, shipDate, status, complete).toString())
                )
        );

        Response response = SerenityRest.lastResponse();
        response.prettyPrint();
        System.out.println("Código de respuesta: " + response.statusCode());

        assertThat(response.statusCode(), equalTo(200));
    }

    public static AddOrderTask withParams(int petId, String shipDate, String status, boolean complete) {
        return Tasks.instrumented(AddOrderTask.class, petId, shipDate, status, complete);
    }
}
