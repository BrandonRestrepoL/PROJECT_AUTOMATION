package com.qavision.automation.interactions;

import com.qavision.automation.actors.Actor;
import com.qavision.automation.ui.Target;
import org.openqa.selenium.By;

public final class SelectOption implements Interaction {

    private final Target dropdownTarget;
    private final String optionText;

    private SelectOption(Target dropdownTarget, String optionText) {
        this.dropdownTarget = dropdownTarget;
        this.optionText = optionText;
    }

    // Método factoría para inicializar la acción de forma fluida
    public static SelectOption from(Target dropdownTarget, String optionText) {
        return new SelectOption(dropdownTarget, optionText);
    }

    @Override
    public void performAs(Actor actor) {
        // 1. Construimos el Target dinámico para la opción en base al estándar de Select2
        Target dynamicOption = Target.the("Option: " + optionText)
                .located(By.xpath("//li[contains(@class, 'select2-results__option') and normalize-space()='" + optionText + "']"));

        // 2. Ejecutamos la secuencia utilizando la robustez autocurativa de nuestra clase Target
        actor.attemptsTo(
                Click.on(dropdownTarget), // Abre el combo (aplica espera y scroll automático)
                Click.on(dynamicOption)    // Selecciona la opción (aplica espera y scroll automático)
        );
    }
}
