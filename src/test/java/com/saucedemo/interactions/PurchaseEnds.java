package com.saucedemo.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;

public class PurchaseEnds implements Interaction {

    public static PurchaseEnds of() {
        return new PurchaseEnds();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
            actor.attemptsTo(
                    Click.on(com.saucedemo.pages.CheckoutOverviewPage.FINISH_BUTTON)
            );
    }
}
