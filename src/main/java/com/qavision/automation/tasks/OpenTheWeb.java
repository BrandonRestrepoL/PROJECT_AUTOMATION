package com.qavision.automation.tasks;

import com.qavision.automation.abilities.BrowseTheWeb;
import com.qavision.automation.actors.Actor;
import com.qavision.automation.utils.CookieConsentHandler;
import com.qavision.automation.utils.ConfigReader;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class OpenTheWeb implements Task {

    private final String url;

    private OpenTheWeb(String url) {
        this.url = url;
    }

    public static OpenTheWeb testingEnvironment() {
        return new OpenTheWeb(ConfigReader.getVariable("environments.target.url"));
    }

    @Override
    public void performAs(Actor actor) {
        int maxRetries = 3;
        int retryCount = 0;
        Exception lastException = null;

        while (retryCount < maxRetries) {
            try {
                log.info("Intento {} de {} para abrir la URL: {}", retryCount + 1, maxRetries, url);
                
                BrowseTheWeb.as(actor).getDriver().get(url);
                
                log.info("Página cargada exitosamente en el intento {}.", retryCount + 1);
                
                CookieConsentHandler.dismissIfPresent(BrowseTheWeb.as(actor).getDriver());
                
                return;
                
            } catch (Exception e) {
                lastException = e;
                retryCount++;
                log.warn("Error al cargar la página en el intento {}: {}. ", retryCount, e.getMessage());
                
                if (retryCount < maxRetries) {
                    try {
                        long delayMillis = 2000; // 2 segundos entre reintentos
                        log.info("Esperando {} ms antes del siguiente reintento...", delayMillis);
                        Thread.sleep(delayMillis);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        log.error("Interrupción durante la espera entre reintentos.", ie);
                        throw new RuntimeException(ie);
                    }
                }
            }
        }

        log.error("No se pudo cargar la página después de {} intentos. URL: {}", maxRetries, url);
        throw new RuntimeException("Fallo al abrir la URL '" + url + "' después de " + maxRetries + " intentos.", lastException);
    }
}