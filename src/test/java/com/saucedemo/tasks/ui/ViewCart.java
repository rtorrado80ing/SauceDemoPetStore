package com.saucedemo.tasks.ui;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.ProductsPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class ViewCart implements Task {

    public static ViewCart of() {
        return new ViewCart();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
               Click.on(ProductsPage.SHOPPING_CART_LINK),
                Click.on(CartPage.CHECKOUT_BUTTON)
        );
    }
}
