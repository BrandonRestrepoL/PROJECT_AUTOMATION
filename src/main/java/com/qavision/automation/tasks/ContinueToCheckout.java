package com.qavision.automation.tasks;

import com.qavision.automation.actors.Actor;
import com.qavision.automation.interactions.Click;
import com.qavision.automation.interactions.Enter;
import com.qavision.automation.interactions.Retry;
import com.qavision.automation.ui.CheckoutPage;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ContinueToCheckout implements Task {

    private final String checkoutType;

    private ContinueToCheckout(String checkoutType) {
        this.checkoutType = checkoutType;
    }

    public static ContinueToCheckout as(String checkoutType) {
        return new ContinueToCheckout(checkoutType);
    }

    @Override
    public void performAs(Actor actor) {
        log.info("Tarea: El actor '{}' continúa al checkout. Modalidad: {}", actor.getName(), checkoutType);

        actor.attemptsTo(
                Click.on(CheckoutPage.BUTTON_CONTINUE_STEP_TARGET),
                Click.on(CheckoutPage.INPUT_BILLING_CITY_CONTAINER_TARGET),
                Click.on(CheckoutPage.BILLING_CITY_SECOND_OPTION_TARGET),
                Enter.theValue("Calle 20").into(CheckoutPage.BILLING_ADDRESS_TARGET),
                Click.on(CheckoutPage.BUTTON_CHECK_TERMS_TARGET),
                Retry.the(Click.on(CheckoutPage.BUTTON_CONTINUE_STEP2_TARGET)).times(3).withDelayOf(1000)
        );

        if ("logueado".equalsIgnoreCase(checkoutType)) {
            log.info("Estrategia: Flujo optimizado para usuario logueado.");
        } else if ("invitado".equalsIgnoreCase(checkoutType)) {
            log.warn("Estrategia: Compra como invitado.");
            throw new UnsupportedOperationException(
                    "El flujo para la modalidad 'invitado' aún no está implementado.");
        } else {
            log.error("Tipo de checkout inválido: {}", checkoutType);
            throw new IllegalArgumentException("Tipo de checkout inválido: " + checkoutType);
        }

        log.debug("Continuación al checkout completada para la modalidad: {}.", checkoutType);
    }
}