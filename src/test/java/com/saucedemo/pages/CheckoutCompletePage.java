package com.saucedemo.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutCompletePage {
    // El sitio de SauceDemo usa típicamente la clase "complete-header" para el header de confirmación
    public static final Target COMPLETE_HEADER = Target.the("complete header")
            .located(By.className("complete-header"));

}