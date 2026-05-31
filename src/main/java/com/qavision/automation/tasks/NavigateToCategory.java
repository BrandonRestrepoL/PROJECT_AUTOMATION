package com.qavision.automation.tasks;

import com.qavision.automation.actors.Actor;
import com.qavision.automation.interactions.Click;
import com.qavision.automation.ui.CatalogPage;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class NavigateToCategory implements Task {

    private final String categoryName;

    // Constructor privado para forzar el uso del método de factoría
    private NavigateToCategory(String categoryName) {
        this.categoryName = categoryName;
    }

    // Método de factoría semántico con parámetros, ideal para tareas de un solo argumento
    public static NavigateToCategory called(String categoryName) {
        return new NavigateToCategory(categoryName);
    }

    @Override
    public void performAs(Actor actor) {
        log.info("Tarea: Navegando dinámicamente hacia la categoría comercial: '{}'", categoryName);

        // Consumimos el Target dinámico que creamos en el turno anterior
        actor.attemptsTo(
                Click.on(CatalogPage.categoryOption(categoryName))
        );

        log.debug("Navegación a la categoría '{}' completada con éxito.", categoryName);
    }
}