package com.saucedemo.questions;

import com.saucedemo.pages.ProductsPage;    // Page Object con localizadores de la página de productos
import net.serenitybdd.screenplay.Actor;    // Actor del patrón Screenplay
import net.serenitybdd.screenplay.Question; // Interfaz que define una "Pregunta" en Screenplay
import net.serenitybdd.screenplay.questions.Text; // Question lista que obtiene texto de un elemento


public class TheCartItemCount implements Question<String> {


    public static TheCartItemCount displayed() {
        return new TheCartItemCount();
    }


    @Override
    public String answeredBy(Actor actor) {

        return Text.of(ProductsPage.SHOPPING_CART_BADGE).answeredBy(actor);
    }
}
