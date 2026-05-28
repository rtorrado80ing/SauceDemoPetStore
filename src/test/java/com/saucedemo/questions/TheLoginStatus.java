package com.saucedemo.questions;

import com.saucedemo.pages.ProductsPage;         // Page Object con los localizadores de la página de productos
import net.serenitybdd.screenplay.Actor;         // Actor del patrón Screenplay
import net.serenitybdd.screenplay.Question;      // Interfaz que define una "Pregunta" (Question) en Screenplay
import net.serenitybdd.screenplay.questions.Visibility; // Question lista de Serenity: evalúa visibilidad de elementos


public class TheLoginStatus implements Question<Boolean> {


    public static TheLoginStatus isSuccessful() {
        return new TheLoginStatus();
    }


    @Override
    public Boolean answeredBy(Actor actor) {

        return Visibility.of(ProductsPage.INVENTORY_CONTAINER).answeredBy(actor);
    }
}
