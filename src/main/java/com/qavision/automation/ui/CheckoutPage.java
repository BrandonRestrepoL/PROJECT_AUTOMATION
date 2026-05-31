package com.qavision.automation.ui;

import org.openqa.selenium.By;

public final class CheckoutPage {

    private CheckoutPage() {
        // Clase utilitaria para la pantalla de Checkout multifase
    }

    public static final By BUTTON_CONTINUE_STEP = By.cssSelector("button.resume-cta[data-step='step2']");
    public static final Target BUTTON_CONTINUE_STEP_TARGET = Target.the("Button to continue to next checkout step").located(BUTTON_CONTINUE_STEP);
    
    public static final By INPUT_BILLING_CITY_CONTAINER = By.id("select2-billing_city-container");
    public static final Target INPUT_BILLING_CITY_CONTAINER_TARGET = Target.the("Billing city dropdown container").located(INPUT_BILLING_CITY_CONTAINER);

    public static final By BILLING_CITY_SECOND_OPTION = By.xpath("//ul[@id='select2-billing_city-results']/li[2]");
    public static final Target BILLING_CITY_SECOND_OPTION_TARGET = Target.the("Second option in city dropdown").located(BILLING_CITY_SECOND_OPTION);

    public static final By BILLING_ADDRESS = By.id("billing_address_1");
    public static final Target BILLING_ADDRESS_TARGET = Target.the("Billing address input field").located(BILLING_ADDRESS);

    public static final By BUTTON_CHECK_TERMS = By.id("terms");
    public static final Target BUTTON_CHECK_TERMS_TARGET = Target.the("Checkbox to check terms and conditions").located(BUTTON_CHECK_TERMS);

    public static final By BUTTON_CONTINUE_STEP2 = By.id("place_order");
    public static final Target BUTTON_CONTINUE_STEP2_TARGET = Target.the("Button to continue to next checkout step").located(BUTTON_CONTINUE_STEP2);

    public static final By BUTTON_WOMPI_PAYMENT = By.cssSelector(".wompi-button-holder button.waybox-button");
    public static final Target BUTTON_WOMPI_PAYMENT_TARGET = Target.the("Wompi payment button").located(BUTTON_WOMPI_PAYMENT);
}