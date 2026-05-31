package com.qavision.automation.actors;

import java.util.HashMap;
import java.util.Map;

import com.qavision.automation.interactions.Performable;
import com.qavision.automation.questions.Question;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Actor {

    private final String name;
    private final Map<Class<?>, Object> abilities = new HashMap<>();

    public Actor(String name) {
        this.name = name;
    }

    public static Actor named(String name) {
        return new Actor(name);
    }

    // Asigna una capacidad al actor (ej: BrowseTheWeb, CallAnApi)
    public <T> Actor can(T ability) {
        abilities.put(ability.getClass(), ability);
        return this;
    }

    // Recupera una capacidad específica que el actor posea
    @SuppressWarnings("unchecked")
    public <T> T usingAbilityTo(Class<T> abilityClass) {
        if (!abilities.containsKey(abilityClass)) {
            throw new IllegalArgumentException(
                    String.format("El actor %s no posee la capacidad: %s", name, abilityClass.getSimpleName()));
        }
        return (T) abilities.get(abilityClass);
    }

    public String getName() {
        return name;
    }

    /**
     * Permite al actor resolver una pregunta utilizando sus habilidades asignadas.
     *
     * @param <T> El tipo de dato esperado como respuesta.
     * @param question La instancia de la pregunta a responder.
     * @return El resultado de la evaluación de la pregunta.
     */
    public <T> T asksFor(Question<T> question) {
        log.debug("El actor '{}' está respondiendo a la pregunta: {}", name, question.getClass().getSimpleName());
        return question.answeredBy(this);
    }

    // Ejecuta una lista de Tareas o Interacciones (ambas son Performable)
    public void attemptsTo(Performable... actions) {
        for (Performable action : actions) {
            action.performAs(this);
        }
    }

    

}