package com.qavision.automation.interactions;

import com.qavision.automation.abilities.BrowseTheWeb;
import com.qavision.automation.actors.Actor;
import com.qavision.automation.ui.Target;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebElement;

@Slf4j 
public class Click implements Interaction {

    private final Target target;

    private Click(Target target) {
        this.target = target;
    }

    // Método estático factory para habilitar la sintaxis fluida: Click.on(Target)
    public static Click on(Target target) {
        return new Click(target);
    }

    @Override
    public void performAs(Actor actor) {
        log.info("El actor {} está intentando hacer clic en: {}", actor.getName(), target);
        
        try {
            // Recuperamos el driver de la habilidad del actor y resolvemos el elemento
            WebElement element = target.resolveFor(BrowseTheWeb.as(actor).getDriver());
            
            log.debug("Elemento localizado exitosamente para: {}", target);
            element.click();
            
        } catch (Exception e) {
            log.warn("No se pudo interactuar con el elemento: {}. Detalle: {}", target, e.getMessage());
            throw e; // Relanzamos la excepción para que JUnit marque la prueba como fallida
        }
    }
}