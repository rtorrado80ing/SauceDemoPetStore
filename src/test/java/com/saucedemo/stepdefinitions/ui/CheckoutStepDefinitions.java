package com.saucedemo.stepdefinitions.ui;

import com.saucedemo.interactions.PurchaseEnds;
import com.saucedemo.questions.CheckoutComplete;
import com.saucedemo.tasks.ui.AddProductsToCart;
import com.saucedemo.tasks.ui.CheckoutInformation;
import com.saucedemo.tasks.ui.ViewCart;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class CheckoutStepDefinitions {

    @Managed
    WebDriver driver;

    private final Actor user = Actor.named("User");

    @Cuando("el usuario agrega dos productos al carrito")
    public void elUsuarioAgregaDosProductosAlCarrito() {
        user.can(BrowseTheWeb.with(driver));
        user.attemptsTo(AddProductsToCart.twoFirstProducts());
    }

    @Cuando("el usuario visualiza el carrito")
    public void elUsuarioVisualizaElCarrito() {
        user.attemptsTo(ViewCart.of());

    }

    @Cuando("el usuario completa el formulario de compra con {string} {string} {string}")
    public void elUsuarioCompletaElFormulario(String firstName, String lastName, String postalCode) {
        user.attemptsTo(CheckoutInformation.with(firstName, lastName, postalCode));
    }

    @Cuando("finaliza la compra")
    public void finalizaLaCompra() {
        user.attemptsTo(PurchaseEnds.of());
    }

    @Entonces("debería ver la confirmación de compra {string}")
    public void deberiaVerConfirmacionDeCompra(String message) {
        user.should(seeThat(CheckoutComplete.isDisplayed(),
                containsString(message)));
    }
}
