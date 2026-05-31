package com.qavision.automation.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class ScrollUtils {

    private ScrollUtils() {
        // Clase utilitaria - Previene instanciación
    }

    /**
     * Hace scroll en la página hasta centrar el elemento web en el viewport.
     * Esto evita que menús colapsables o headers fijos tapen el elemento al dar clic.
     */
    public static void toElementCenter(WebDriver driver, WebElement element) {
        if (driver instanceof JavascriptExecutor jsExecutor) {
            jsExecutor.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
            // Sutil espera para permitir que la animación de scroll del navegador finalice de forma estable
            try {
                Thread.sleep(300); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}