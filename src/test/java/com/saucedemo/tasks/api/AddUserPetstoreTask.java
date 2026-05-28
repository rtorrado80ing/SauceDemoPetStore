package com.saucedemo.tasks.api;

import com.saucedemo.entities.AddUserPetstoreEntity;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Post;
import org.apache.http.HttpHeaders;

import static com.saucedemo.endpoints.PetstoreEndpoints.CREATE_USER;
import static com.saucedemo.utils.Environments.getVariable;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;


public class AddUserPetstoreTask implements Task {


    private final int id;
    private final String username;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String password;
    private final int userStatus;

    public AddUserPetstoreTask(int id, String username, String firstName, String lastName,
                               String email, String password, int userStatus) {
        this.id = id;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.userStatus = userStatus;
    }


    @Override
    public <T extends Actor> void performAs(T actor) {


        theActorInTheSpotlight().whoCan(CallAnApi.at(getVariable("BASE_URL")));

        System.out.println("\nCreando usuario Petstore: " + username);

        // Ejecutar POST request
        actor.attemptsTo(
                Post.to(CREATE_USER).with(
                        request -> request
                                .header(HttpHeaders.CONTENT_TYPE, "application/json")
                                .log().all()
                                .body(AddUserPetstoreEntity.createBody(
                                        id, username, firstName, lastName, email, password, userStatus).toString())
                )
        );


        Response response = SerenityRest.lastResponse();
        System.out.println("\n-----Response------------");
        response.prettyPrint();
        System.out.println("Status Code: " + response.getStatusCode());

        assertThat(response.statusCode(), equalTo(200));
    }


    public static AddUserPetstoreTask withParams(int id, String username, String firstName, String lastName,
                                                 String email, String password, int userStatus) {
        return Tasks.instrumented(AddUserPetstoreTask.class,
                id, username, firstName, lastName, email, password, userStatus);
    }
}
