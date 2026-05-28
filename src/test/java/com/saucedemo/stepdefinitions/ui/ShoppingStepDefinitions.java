package com.saucedemo.stepdefinitions.ui;

import com.saucedemo.pages.ProductsPage;              // Page Object con localizadores de la página de productos
import com.saucedemo.questions.TheCartItemCount;      // Question que obtiene la cantidad de ítems en el carrito
import com.saucedemo.questions.TheNumberOfProducts;   // Question que cuenta cuántos productos hay disponibles
import com.saucedemo.tasks.ui.AddProductToCart;          // Task para agregar un producto al carrito
import com.saucedemo.tasks.ui.Login;                     // Task para iniciar sesión
import com.saucedemo.tasks.ui.NavigateToSauceDemo;       // Task para navegar a la página inicial

/* ---------------------------------------------------------------------------
   Imports de Cucumber en español (Dado, Cuando, Entonces, Y)
--------------------------------------------------------------------------- */
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

/* ---------------------------------------------------------------------------
   Imports de Serenity Screenplay
--------------------------------------------------------------------------- */
import net.serenitybdd.annotations.Managed;                  // Manejo automático del WebDriver
import net.serenitybdd.screenplay.Actor;                     // Actor del patrón Screenplay
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;    // Habilidad de navegar en la web
import net.serenitybdd.screenplay.questions.Visibility;      // Question: verificar visibilidad de un elemento

/* ---------------------------------------------------------------------------
   Imports de validaciones (assertions)
--------------------------------------------------------------------------- */
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat; // Para expresiones de verificación
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;

import org.openqa.selenium.WebDriver; // Driver de Selenium que usa el Actor


public class ShoppingStepDefinitions {

    @Managed
    WebDriver driver;


    private final Actor user = Actor.named("User");

    @Dado("que el usuario está en la página de inicio de sesión de SauceDemo")
    public void queElUsuarioEstaEnLaPaginaDeInicioDeSesion() {
        user.can(BrowseTheWeb.with(driver));
        user.attemptsTo(NavigateToSauceDemo.page());
    }

    @Y("el usuario inicia sesión con credenciales estándar")
    public void elUsuarioIniciaSesionConCredencialesEstandar() {
        user.attemptsTo(Login.withDefaultCredentials());
    }

    @Cuando("el usuario agrega el primer producto al carrito")
    public void theUserAddsTheFirstProductToTheCart() {
        user.attemptsTo(AddProductToCart.firstProduct());
    }

    @Entonces("el carrito de compras debería mostrar {int} artículo")
    public void theShoppingCartShouldShowItem(int expectedCount) {

        user.should(seeThat(TheCartItemCount.displayed(),
                equalTo(String.valueOf(expectedCount))));
    }

    @Y("la insignia del carrito debería ser visible")
    public void theCartBadgeShouldBeVisible() {
        user.should(seeThat(Visibility.of(ProductsPage.SHOPPING_CART_BADGE), is(true)));
    }


    @Entonces("el usuario debería ver el inventario de productos")
    public void theUserShouldSeeTheProductsInventory() {
        user.should(seeThat(Visibility.of(ProductsPage.INVENTORY_CONTAINER), is(true)));
    }

    @Y("múltiples productos deberían estar disponibles para compra")
    public void multipleProductsShouldBeAvailableForPurchase() {
        user.should(seeThat(TheNumberOfProducts.displayed(), greaterThan(0)));
    }
}
