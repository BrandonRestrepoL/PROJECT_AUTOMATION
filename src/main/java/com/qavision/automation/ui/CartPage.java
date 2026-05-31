package com.qavision.automation.ui;

import org.openqa.selenium.By;

public final class CartPage {

    private CartPage() {
        // Clase utilitaria para el flujo de pago y validaciones
    }

    // --- Navegación del Carrito ---
    public static final By BUTTON_VIEW_CART = By.cssSelector(".cart-contents"); 
    public static final Target BUTTON_VIEW_CART_TARGET = Target.the("View cart button").located(BUTTON_VIEW_CART);

    public static final By BUTTON_PROCEED_TO_CHECKOUT = By.cssSelector(".checkout-button");
    public static final Target BUTTON_PROCEED_TO_CHECKOUT_TARGET = Target.the("Proceed to checkout button").located(BUTTON_PROCEED_TO_CHECKOUT);

    // --- Pasarela de Pagos (Validación Happy Path) ---
    public static final By BUTTON_WOMPI_PAYMENT = By.cssSelector("#payment_method_wompi, .wompi-payment-button"); // Ajustar selector real del plugin Wompi
    public static final Target BUTTON_WOMPI_PAYMENT_TARGET = Target.the("Pagar con Wompi button").located(BUTTON_WOMPI_PAYMENT);

    // --- Validaciones Sad Path (Carrito Vacío) ---
    public static final By TEXT_EMPTY_CART_MESSAGE = By.cssSelector(".cart-empty, .woocommerce-info");
    public static final Target TEXT_EMPTY_CART_MESSAGE_TARGET = Target.the("Empty cart alert message").located(TEXT_EMPTY_CART_MESSAGE);
}