package com.saucedemo.questions;

import com.saucedemo.pages.ProductsPage;    // Page Object con los localizadores de la página de productos
import net.serenitybdd.screenplay.Actor;    // Actor del patrón Screenplay
import net.serenitybdd.screenplay.Question; // Interfaz que define una "Pregunta" en Screenplay


public class TheNumberOfProducts implements Question<Integer> {


    public static TheNumberOfProducts displayed() {
        return new TheNumberOfProducts();
    }


    @Override
    public Integer answeredBy(Actor actor) {
        return ProductsPage.PRODUCT_ITEMS.resolveAllFor(actor).size();
    }
}
