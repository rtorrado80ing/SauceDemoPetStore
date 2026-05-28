package com.saucedemo.tasks.ui;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import com.saucedemo.pages.CheckoutInformationPage;


public class CheckoutInformation implements Task {

    private final String firstName;
    private final String lastName;
    private final String postalCode;

    public CheckoutInformation(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }

    public static CheckoutInformation with(String firstName, String lastName, String postalCode) {
        return new CheckoutInformation(firstName, lastName, postalCode);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(firstName).into(CheckoutInformationPage.FIRST_NAME),
                Enter.theValue(lastName).into(CheckoutInformationPage.LAST_NAME),
                Enter.theValue(postalCode).into(CheckoutInformationPage.POSTAL_CODE),
                Click.on(CheckoutInformationPage.CONTINUE_BUTTON)
        );
    }
}