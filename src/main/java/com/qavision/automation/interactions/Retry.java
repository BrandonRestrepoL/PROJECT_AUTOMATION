package com.qavision.automation.interactions;

import com.qavision.automation.actors.Actor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Retry implements Interaction {

    private final Performable action;
    private final int maxAttempts;
    private final long delayMillis;

    private Retry(Performable action, int maxAttempts, long delayMillis) {
        this.action = action;
        this.maxAttempts = maxAttempts;
        this.delayMillis = delayMillis;
    }

    public static Retry the(Performable action) {
        return new Retry(action, 3, 500); // Por defecto: 3 intentos con 500ms entre intentos
    }

    public Retry times(int attempts) {
        return new Retry(this.action, attempts, this.delayMillis);
    }

    public Retry withDelayOf(long milliseconds) {
        return new Retry(this.action, this.maxAttempts, milliseconds);
    }

    @Override
    public void performAs(Actor actor) {
        Exception lastException = null;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                log.info("Intento {} de {} para ejecutar la acción...", attempt, maxAttempts);
                action.performAs(actor);
                log.info("Acción ejecutada exitosamente en el intento {}.", attempt);
                return; // Éxito, salir del loop
            } catch (Exception e) {
                lastException = e;
                log.warn("Intento {} falló: {}. ", attempt, e.getMessage());

                if (attempt < maxAttempts) {
                    try {
                        Thread.sleep(delayMillis);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        log.error("Interrupción durante la espera entre reintentos.", ie);
                        throw new RuntimeException(ie);
                    }
                }
            }
        }

        // Si llegamos aquí, todos los intentos fallaron
        log.error("La acción falló después de {} intentos.", maxAttempts);
        throw new RuntimeException("Acción falló después de " + maxAttempts + " intentos.", lastException);
    }
}
