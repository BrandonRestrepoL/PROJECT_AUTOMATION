package com.qavision.automation.ui;

import org.openqa.selenium.By;

public final class CookiePage {

    private CookiePage() {
        // Clase utilitaria de constantes de UI
    }

    public static final By BUTTON_ACCEPT_COOKIES = By.id("cookiescript_accept");
    public static final Target BUTTON_ACCEPT_COOKIES_TARGET = Target.the("Accept cookies button").located(BUTTON_ACCEPT_COOKIES);
}
