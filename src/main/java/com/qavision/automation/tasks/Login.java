package com.qavision.automation.tasks;

import com.qavision.automation.actors.Actor;
import com.qavision.automation.interactions.Click;
import com.qavision.automation.interactions.Enter;
import com.qavision.automation.ui.HomePage;
import com.qavision.automation.ui.UserPage;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Login implements Task {

    private final String username;
    private final String password;

    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static Builder withCredentials() {
        return new Builder();
    }

    @Override
    public void performAs(Actor actor) {
        log.info("Tarea: Iniciando sesión en la plataforma para el usuario: {}", username);

        actor.attemptsTo(
                // 1. Aseguramos estar en la vista de Mi Cuenta / Login
                Click.on(HomePage.ICON_USER_TARGET),
                
                // 2. Inyectamos las credenciales utilizando tus nuevos Targets
                Enter.theValue(username).into(UserPage.INPUT_LOGIN_CEDULA_TARGET),
                Enter.theValue(password).into(UserPage.INPUT_LOGIN_PASSWORD_TARGET),
                
                // 3. Procesamos el ingreso
                Click.on(UserPage.BUTTON_LOGIN_TARGET)
        );

        log.debug("Formulario de autenticación enviado. Esperando sesión activa...");
    }

    // Builder fluido alineado al estándar de tu framework
    public static class Builder {
        private String username;
        private String password;

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Login login() {
            return new Login(username, password);
        }
    }
}
