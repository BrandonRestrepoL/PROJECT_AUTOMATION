package com.qavision.automation.ui;

import org.openqa.selenium.By;

public final class CatalogPage {

    private CatalogPage() {
        // Clase utilitaria para elementos del catálogo
    }

    // Selector base utilizando XPath parametrizado para el menú
    private static final String DYNAMIC_CATEGORY_XPATH = "//ul[@id='menu-categories-menu']//a[text()='%s']";

    public static Target categoryOption(String categoryName) {
        String xpathFormatted = String.format(DYNAMIC_CATEGORY_XPATH, categoryName);
        return Target.the("Category menu option: " + categoryName).located(By.xpath(xpathFormatted));
    }

    public static final By ALL_PRODUCTS = By.cssSelector(".group");
    public static final Target ALL_PRODUCTS_TARGET = Target.the("All visible products in grid").located(ALL_PRODUCTS);

    // --- Elementos individuales de la ficha de producto (Siguientes pasos) ---
    public static final By SELECT_SIZE = By.id("pa_talla");
    public static final Target SELECT_SIZE_TARGET = Target.the("Size dropdown").located(SELECT_SIZE);

    public static final By SELECT_COLOR = By.id("pa_color");
    public static final Target SELECT_COLOR_TARGET = Target.the("Color dropdown").located(SELECT_COLOR);

    public static final By BUTTON_ADD_TO_CART = By.cssSelector(".single_add_to_cart_button");
    public static final Target BUTTON_ADD_TO_CART_TARGET = Target.the("Add to cart button").located(BUTTON_ADD_TO_CART);
}