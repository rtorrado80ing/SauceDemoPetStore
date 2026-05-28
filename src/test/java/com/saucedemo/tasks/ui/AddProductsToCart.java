package com.saucedemo.tasks.ui;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import com.saucedemo.pages.ProductsPage;


public class AddProductsToCart implements Task {

    public static AddProductsToCart twoFirstProducts() {
        return new AddProductsToCart();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ProductsPage.FIRST_ADD_TO_CART_BUTTON),
                Click.on(ProductsPage.SECOND_ADD_TO_CART_BUTTON) // Requiere que añadas este selector en ProductsPage
        );
    }
}