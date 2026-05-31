package com.qavision.automation.tasks;

import com.qavision.automation.actors.Actor;
import com.qavision.automation.interactions.Click;
import com.qavision.automation.interactions.ClickOnRandom;
import com.qavision.automation.ui.CatalogPage;
import com.qavision.automation.ui.ProductDetailPage;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SelectProduct implements Task {

    // Constructor privado para adherirse al patrón de factoría
    private SelectProduct() {
    }

    // Método de factoría semántico para una lectura limpia en el Step Definition
    public static SelectProduct fromTheGrid() {
        return new SelectProduct();
    }

    @Override
    public void performAs(Actor actor) {
        log.info("Tarea: El actor '{}' se dispone a seleccionar un producto al azar de la parrilla.", actor.getName());

        // Consumimos la interacción personalizada pasando el Target de la colección completa
        actor.attemptsTo(
                ClickOnRandom.of(CatalogPage.ALL_PRODUCTS_TARGET),

                ClickOnRandom.of(ProductDetailPage.SIZE_BUTTONS_TARGET),

                Click.on(ProductDetailPage.BUTTON_ADD_TO_CART_TARGET)
        );

        

        log.debug("Producto seleccionado aleatoriamente con éxito.");
    }
}