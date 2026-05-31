package com.qavision.automation.actors;

public final class OnStage {

    // ThreadLocal asegura que cada hilo de JUnit 5 tenga su propia instancia de Actor
    private static final ThreadLocal<Actor> stageDriver = new ThreadLocal<>();

    private OnStage() {
        // Constructor privado para evitar instanciación de clase utilitaria
    }

    /**
     * Convoca a un actor al escenario de pruebas actual.
     * @param actorName Nombre del actor
     * @return El objeto Actor creado o recuperado para este hilo
     */
    public static Actor theActorCalled(String actorName) {
        if (stageDriver.get() == null || !stageDriver.get().getName().equals(actorName)) {
            stageDriver.set(Actor.named(actorName));
        }
        return stageDriver.get();
    }

    /**
     * Recupera el actor que se encuentra actualmente activo en el hilo de ejecución.
     */
    public static Actor theActorInTheSpotlight() {
        if (stageDriver.get() == null) {
            throw new IllegalStateException("No hay ningún actor en el escenario para el hilo actual.");
        }
        return stageDriver.get();
    }

    /**
     * Limpia el escenario al finalizar la prueba (Evita fugas de memoria en ThreadLocal).
     */
    public static void drawTheCurtain() {
        stageDriver.remove();
    }
}