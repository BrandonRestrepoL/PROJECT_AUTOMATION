package com.qavision.automation.ui;

import org.openqa.selenium.By;

public final class ProductDetailPage {

    private ProductDetailPage() {
       
    }

    // =========================================================================
    // Colección de botones de variación de talla visibles en la UI de Bon-Bonite
    // =========================================================================
    public static final By SIZE_BUTTONS = By.cssSelector(".variation-button:not(.disabled)");
    public static final Target SIZE_BUTTONS_TARGET = Target.the("Visible product size buttons collection").located(SIZE_BUTTONS);

    // --- Siguiente paso: Botón de añadir al carrito ---
    public static final By BUTTON_ADD_TO_CART = By.cssSelector(".single_add_to_cart_button");
    public static final Target BUTTON_ADD_TO_CART_TARGET = Target.the("Add to cart button").located(BUTTON_ADD_TO_CART);
}
