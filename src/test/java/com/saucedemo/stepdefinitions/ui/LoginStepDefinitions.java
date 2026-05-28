package com.saucedemo.stepdefinitions.ui;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.questions.TheLoginStatus;
import com.saucedemo.tasks.ui.*;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;


import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

import org.openqa.selenium.WebDriver;


public class LoginStepDefinitions {

    @Managed
    WebDriver driver;


    private final Actor user = Actor.named("User");

    @Given("the user is on the SauceDemo login page")
    public void theUserIsOnTheSauceDemoLoginPage() {
        user.can(BrowseTheWeb.with(driver));
        user.attemptsTo(NavigateToSauceDemo.page());
    }

    @When("the user logs in with standard credentials")
    public void theUserLogsInWithStandardCredentials() {
        user.attemptsTo(Login.withDefaultCredentials());
    }


    @When("the user attempts to login with username {string} and password {string}")
    public void theUserAttemptsToLoginWithUsernameAndPassword(String username, String password) {
        user.attemptsTo(Login.withCredentials(username,password));
    }


    @Then("the user should be redirected to the products page")
    public void theUserShouldBeRedirectedToTheProductsPage() {
        user.should(seeThat(TheLoginStatus.isSuccessful(), is(true)));
    }

    @And("the products page should display the inventory")
    public void theProductsPageShouldDisplayTheInventory() {
        user.should(seeThat(Visibility.of(ProductsPage.INVENTORY_CONTAINER), is(true)));
        user.should(seeThat(Text.of(ProductsPage.PAGE_TITLE), equalTo("Products")));
    }


    @Then("an error message should be displayed")
    public void anErrorMessageShouldBeDisplayed() {
        user.should(seeThat(Visibility.of(LoginPage.ERROR_MESSAGE), is(true)));
    }

    @And("the user should remain on the login page")
    public void theUserShouldRemainOnTheLoginPage() {
        user.should(seeThat(Visibility.of(LoginPage.LOGO), is(true)));
    }


}
