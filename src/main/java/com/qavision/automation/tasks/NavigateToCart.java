package com.qavision.automation.tasks;

import com.qavision.automation.actors.Actor;
import com.qavision.automation.interactions.Click;
import com.qavision.automation.ui.CartPage;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class NavigateToCart implements Task {

    private NavigateToCart() {
    }

    public static NavigateToCart toCart() {
        return new NavigateToCart();
    }

    @Override
    public void performAs(Actor actor) {
        log.info("Tarea: El actor '{}' ingresa al carrito.", actor.getName());

        actor.attemptsTo(
                Click.on(CartPage.BUTTON_VIEW_CART_TARGET),
                Click.on(CartPage.BUTTON_PROCEED_TO_CHECKOUT_TARGET)
        );

        log.debug("Navegación al carrito completada exitosamente.");
    }
}