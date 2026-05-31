package com.qavision.automation.questions;

import com.qavision.automation.actors.Actor;

/**
 * Interfaz funcional que define la estructura base para realizar consultas (Questions)
 * sobre el estado de la aplicación bajo el patrón Screenplay.
 *
 * @param <T>
 */
@FunctionalInterface
public interface Question<T> {

    /**
     * Responde a la pregunta formulada utilizando las habilidades del actor.
     *
     * @param actor 
     * @return
     */
    T answeredBy(Actor actor);
}