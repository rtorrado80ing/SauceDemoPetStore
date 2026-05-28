package com.saucedemo.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutOverviewPage {
    public static final Target FINISH_BUTTON = Target.the("finish button")
            .located(By.id("finish"));

    public static final Target SUMMARY_TOTAL = Target.the("summary total")
            .located(By.className("summary_total_label"));
}