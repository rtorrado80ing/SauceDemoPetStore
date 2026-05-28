package com.saucedemo.tasks.api;

import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Get;

import static com.saucedemo.endpoints.PetstoreEndpoints.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;


public class FindAvailablePetsTask implements Task {


    @Override
    public <T extends Actor> void performAs(T actor) {

        theActorInTheSpotlight().whoCan(CallAnApi.at(BASE_URL));

        System.out.println("\nQa tester get available pets task");


        actor.attemptsTo(
                Get.resource(FIND_AVAILABLE_PETS)
                        .with(request -> request
                                .header("Content-Type", "application/json")
                                .log().all()
                        )
        );


        Response response = SerenityRest.lastResponse();
        response.prettyPrint();
        System.out.println("Status Code: " + response.getStatusCode());

        assertThat("Código de respuesta esperado", response.getStatusCode(), equalTo(200));
    }


    public static FindAvailablePetsTask fromApi() {
        return Tasks.instrumented(FindAvailablePetsTask.class);
    }
}
