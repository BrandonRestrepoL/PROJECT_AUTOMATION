package com.qavision.automation.interactions;

import com.qavision.automation.actors.Actor;

@FunctionalInterface
public interface Interaction extends Performable {
    void performAs(Actor actor);
}