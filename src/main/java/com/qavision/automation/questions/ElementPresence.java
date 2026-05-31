package com.qavision.automation.questions;

import com.qavision.automation.abilities.BrowseTheWeb;
import com.qavision.automation.actors.Actor;
import com.qavision.automation.ui.Target;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;

@Slf4j
public class ElementPresence implements Question<Boolean> {

    private final By locator;
    private final Target target;

    public ElementPresence(By locator) {
        this.locator = locator;
        this.target = null;
    }

    public ElementPresence(Target target) {
        this.locator = null;
        this.target = target;
    }

    public static ElementPresence of(By locator) {
        return new ElementPresence(locator);
    }

    public static ElementPresence of(Target target) {
        return new ElementPresence(target);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        log.info("Question: Verificando presencia del selector en la UI.");
        var driver = BrowseTheWeb.as(actor).getDriver();

        try {
            boolean present;
            if (target != null) {
                try {
                    target.resolveFor(driver);
                    present = true;
                } catch (Exception ex) {
                    present = false;
                }
            } else {
                present = !driver.findElements(locator).isEmpty();
            }
            log.debug("Presencia comprobada: {}", present);
            return present;
        } catch (Exception e) {
            log.warn("Error comprobando presencia del elemento: {}", e.getMessage());
            return false;
        }
    }
}
