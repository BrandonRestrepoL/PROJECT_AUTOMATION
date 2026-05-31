package com.qavision.automation.interactions;

import com.qavision.automation.actors.Actor;
import com.qavision.automation.abilities.BrowseTheWeb;
import com.qavision.automation.ui.Target;
import com.qavision.automation.utils.ScrollUtils;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebElement;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Slf4j
public class ClickOnRandom implements Interaction {

    private final Target target;
    private final Random random = new Random();

    private ClickOnRandom(Target target) {
        this.target = target;
    }

    public static ClickOnRandom of(Target target) {
        return new ClickOnRandom(target);
    }

    @Override
    public void performAs(Actor actor) {
        var driver = BrowseTheWeb.as(actor).getDriver();
        
        log.info("Interacción: Localizando elementos aleatorios para: '{}'", target.getName());
        
        target.resolveFor(driver);

        List<WebElement> rawElements = driver.findElements(target.getLocator());

        List<WebElement> interactableElements = rawElements.stream()
                .filter(WebElement::isDisplayed) // Elimina elementos ocultos, skeletons o estructuradores de diseño a 0px
                .filter(WebElement::isEnabled)   // Asegura que no estén deshabilitados
                .collect(Collectors.toList());

        if (interactableElements.isEmpty()) {
            throw new IllegalStateException("Error Crítico: No se encontraron elementos visibles o interactuables para el Target: " + target.getName());
        }

        int randomIndex = random.nextInt(interactableElements.size());
        WebElement chosenElement = interactableElements.get(randomIndex);

        log.info("Parrilla calibrada: De {} elementos totales en el DOM, {} son interactuables. Seleccionando índice aleatorio: {}", 
                rawElements.size(), interactableElements.size(), randomIndex);

        ScrollUtils.toElementCenter(driver, chosenElement);

        chosenElement.click();
        log.debug("Clic aleatorio ejecutado con éxito sobre el índice: {}", randomIndex);
    }
}