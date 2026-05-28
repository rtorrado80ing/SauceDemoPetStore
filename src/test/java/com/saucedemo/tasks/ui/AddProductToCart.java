package com.saucedemo.tasks.ui;

import com.saucedemo.pages.ProductsPage;       // Page Object con los localizadores de la página de productos
import net.serenitybdd.screenplay.Actor;       // Representa al usuario/actor en el patrón Screenplay
import net.serenitybdd.screenplay.Task;        // Interfaz que define una Tarea en Screenplay
import net.serenitybdd.screenplay.actions.Click; // Acción Screenplay para hacer clic sobre un Target

public class AddProductToCart implements Task {


    public static AddProductToCart firstProduct() {
        return new AddProductToCart();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ProductsPage.FIRST_ADD_TO_CART_BUTTON) // Acción: clic en el botón "Add to Cart"
        );
    }
}
