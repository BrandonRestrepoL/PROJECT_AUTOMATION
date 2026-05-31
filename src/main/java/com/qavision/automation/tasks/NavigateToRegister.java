package com.qavision.automation.tasks;

import com.qavision.automation.actors.Actor;
import com.qavision.automation.interactions.Click;
import com.qavision.automation.ui.HomePage;
import com.qavision.automation.ui.UserPage;
import lombok.extern.slf4j.Slf4j;



@Slf4j
public class NavigateToRegister implements Task {

    // Método de factoría usando Java puro
    public static NavigateToRegister onThePlatform() {
        return new NavigateToRegister();
    }

    @Override
    public void performAs(Actor actor) {
        log.info("Task: Navigating to the registration form.");
        
        actor.attemptsTo(
                Click.on(HomePage.ICON_USER_TARGET),
                Click.on(UserPage.LINK_REGISTRATE_TARGET)
        );
        
        log.debug("Navigation to registration form completed.");
    }
}