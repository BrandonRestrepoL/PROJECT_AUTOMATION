package com.qavision.automation.interactions; // Ajusta el paquete según tu gusto

import com.qavision.automation.actors.Actor;

@FunctionalInterface
public interface Performable {
    void performAs(Actor actor);
}