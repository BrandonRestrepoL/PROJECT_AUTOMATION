package com.qavision.automation.questions;

import com.qavision.automation.abilities.BrowseTheWeb;
import com.qavision.automation.actors.Actor;
import com.qavision.automation.ui.Target;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;

@Slf4j
public class TextOf implements Question<String> {

    private final By locator;
    private final Target target;

    public TextOf(By locator) {
        this.locator = locator;
        this.target = null;
    }

    public TextOf(Target target) {
        this.locator = null;
        this.target = target;
    }

    public static TextOf element(By target) {
        return new TextOf(target);
    }

    public static TextOf element(Target target) {
        return new TextOf(target);
    }

    @Override
    public String answeredBy(Actor actor) {
        log.info("Question: Extrayendo el texto del elemento UI.");
        
        // Recuperamos el driver mediante la habilidad del actor
        var driver = BrowseTheWeb.as(actor).getDriver();
        
        String extractedText;
        if (target != null) {
            // Buscamos el elemento por Target y obtenemos su texto
            extractedText = target.resolveFor(driver).getText();
            log.debug("Texto recuperado del Target [{}]: '{}'", target, extractedText);
        } else {
            // Buscamos el elemento por locator By y obtenemos su texto
            extractedText = driver.findElement(locator).getText();
            log.debug("Texto recuperado del selector [{}]: '{}'", locator.toString(), extractedText);
        }
        return extractedText;
    }
}