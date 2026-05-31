package com.qavision.automation.interactions;

import com.qavision.automation.abilities.BrowseTheWeb;
import com.qavision.automation.actors.Actor;
import com.qavision.automation.ui.Target;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebElement;

@Slf4j
public class Enter implements Interaction {

    private final String value;
    private final Target target;

    private Enter(String value, Target target) {
        this.value = value;
        this.target = target;
    }

    public static EnterBuilder theValue(String value) {
        return target -> new Enter(value, target);
    }

    @Override
    public void performAs(Actor actor) {
        log.info("El actor {} ingresa texto en: {}", actor.getName(), target);
        try {
            WebElement element = target.resolveFor(BrowseTheWeb.as(actor).getDriver());
            element.clear();
            element.sendKeys(value);
            log.debug("Texto ingresado en {}: {}", target, value);
        } catch (Exception e) {
            log.warn("No se pudo ingresar texto en {}. Detalle: {}", target, e.getMessage());
            throw e;
        }
    }

    @FunctionalInterface
    public interface EnterBuilder {
        Enter into(Target target);
    }
}
