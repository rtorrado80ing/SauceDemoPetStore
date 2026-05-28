package com.saucedemo.questions;

import com.saucedemo.pages.CheckoutCompletePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;



public class CheckoutComplete implements Question<String> {

        public static CheckoutComplete isDisplayed() {
            return new CheckoutComplete();
        }
    @Override
    public String answeredBy(Actor actor) {

        return Text.of(CheckoutCompletePage.COMPLETE_HEADER).answeredBy(actor);
    }
}
