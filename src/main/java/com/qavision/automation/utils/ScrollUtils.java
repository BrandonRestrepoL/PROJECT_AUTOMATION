package com.qavision.automation.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class ScrollUtils {

    private ScrollUtils() {
        // Clase utilitaria - Previene instanciación
    }

    public static void toElementCenter(WebDriver driver, WebElement element) {
        if (driver instanceof JavascriptExecutor jsExecutor) {
            // Cambiamos 'smooth' por 'instant' para que el navegador mueva el visor de inmediato
            jsExecutor.executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
        }
    }
}