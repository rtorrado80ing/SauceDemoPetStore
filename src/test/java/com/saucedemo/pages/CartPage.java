package com.saucedemo.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPage {
    public static final Target CART_ITEM = Target.the("cart item")
            .located(By.className("cart_item"));
    public static final Target CHECKOUT_BUTTON = Target.the("checkout button")
            .located(By.id("checkout"));
}