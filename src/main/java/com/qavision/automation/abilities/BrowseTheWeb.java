package com.qavision.automation.abilities;

import com.qavision.automation.actors.Actor;
import org.openqa.selenium.WebDriver;

/**
 * Representa la capacidad que tiene un Actor para interactuar con un navegador web
 * utilizando Selenium WebDriver.
 */
public class BrowseTheWeb {

    private final WebDriver driver;

    // El constructor es privado para forzar el uso del método estático "with"
    private BrowseTheWeb(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Instancia la habilidad asignándole un WebDriver específico.
     * @param driver Instancia de Selenium WebDriver (Chrome, Firefox, etc.)
     */
    public static BrowseTheWeb with(WebDriver driver) {
        return new BrowseTheWeb(driver);
    }

    /**
     * Permite recuperar esta habilidad directamente desde el Actor de forma semántica.
     * Ejemplo: BrowseTheWeb.as(actor).getDriver();
     */
    public static BrowseTheWeb as(Actor actor) {
        return actor.usingAbilityTo(BrowseTheWeb.class);
    }

    /**
     * Retorna la instancia del WebDriver asignada a esta habilidad.
     */
    public WebDriver getDriver() {
        return this.driver;
    }
}
