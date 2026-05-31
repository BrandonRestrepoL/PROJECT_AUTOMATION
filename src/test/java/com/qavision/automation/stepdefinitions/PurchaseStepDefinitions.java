package com.qavision.automation.stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.qavision.automation.actors.OnStage;
import com.qavision.automation.questions.ElementPresence;
import com.qavision.automation.tasks.ContinueToCheckout;
import com.qavision.automation.tasks.NavigateToCart;
import com.qavision.automation.tasks.NavigateToCategory;
import com.qavision.automation.tasks.SelectProduct;
import com.qavision.automation.ui.CheckoutPage;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PurchaseStepDefinitions {

    @Dado("que navega al módulo {string}")
    public void queNavegaAlModulo(String categoria) {
        log.info("Step: El actor solicita navegar al módulo del catálogo: '{}'", categoria);

        OnStage.theActorInTheSpotlight().attemptsTo(
                NavigateToCategory.called(categoria));
    }

    @Cuando("selecciona un producto de la lista eligiendo su talla para añadirlo al carrito")
    public void seleccionaUnProductoDeLaListaEligiendoSuTallaYColorParaAnadirloAlCarrito() {
        log.info("Step: El actor procede a seleccionar un producto al azar de la sección actual.");

        OnStage.theActorInTheSpotlight().attemptsTo(
                SelectProduct.fromTheGrid());

        log.info("Step: Clic aleatorio ejecutado. El navegador debería redirigir a la ficha del producto.");
    }

    @Cuando("decide ingresar al carrito para finalizar la compra como {string}")
    public void decideIngresarAlCarritoParaFinalizarLaCompraComo(String tipoCheckout) {
        String tipoCheckoutProcesado = tipoCheckout.trim().toLowerCase();

        log.info("Step: El actor decide avanzar hacia el carrito bajo la modalidad sanitizada: '{}'",
                tipoCheckoutProcesado);

        OnStage.theActorInTheSpotlight().attemptsTo(
                NavigateToCart.toCart(),
                ContinueToCheckout.as(tipoCheckoutProcesado));

        log.info("Step: Transición al carrito y avance al checkout ejecutada correctamente.");
    }

    @Entonces("debería visualizar el boton Pagar con Wompi en la interfaz de finalizar compra")
    public void deberiaVisualizarElBotonPagarConWompiEnLaInterfazDeFinalizarCompra() {
        log.info("Step: Validando que la pasarela de pagos Wompi se haya cargado correctamente en la interfaz.");

        // CORRECCIÓN: Recuperamos al actor que ya viene interactuando en el flujo
        Boolean estaPresenteElBoton = OnStage.theActorInTheSpotlight().asksFor(
                ElementPresence.of(CheckoutPage.BUTTON_WOMPI_PAYMENT_TARGET));

        // Realizamos el Assert de ingeniería para asegurar el éxito del caso de prueba
        assertTrue(estaPresenteElBoton,
                "¡Error Crítico! El botón de pago de Wompi no se visualiza en la interfaz de finalizar compra.");

        log.info("Step: ¡Éxito! El botón 'Paga con Wompi' está presente en el checkout.");
    }
}
