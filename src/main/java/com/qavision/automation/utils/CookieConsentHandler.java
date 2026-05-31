package com.qavision.automation.utils;

import com.qavision.automation.ui.CookiePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public final class CookieConsentHandler {

    private CookieConsentHandler() {
        // Utilidad estática
    }

    public static void dismissIfPresent(WebDriver driver) {
        if (driver == null) {
            return;
        }

        try {
            List<WebElement> acceptButtons = driver.findElements(CookiePage.BUTTON_ACCEPT_COOKIES);
            if (!acceptButtons.isEmpty()) {
                WebElement acceptButton = acceptButtons.get(0);
                if (acceptButton.isDisplayed() && acceptButton.isEnabled()) {
                    acceptButton.click();
                }
            }
        } catch (Exception ignored) {
            // No hace falta nada si no aparece el banner de cookies o no es interactivo
        }
    }
}
