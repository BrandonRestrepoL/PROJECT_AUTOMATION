package com.qavision.automation.tasks;

import com.qavision.automation.actors.Actor;
import com.qavision.automation.interactions.Click;
import com.qavision.automation.interactions.Enter;
import com.qavision.automation.ui.ProfilePage;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class UpdateProfile implements Task {

    private final String firstName;
    private final String email;

    public UpdateProfile(String firstName, String email) {
        this.firstName = firstName;
        this.email = email;
    }

    public static Builder withData() {
        return new Builder();
    }

    @Override
    public void performAs(Actor actor) {
        log.info("Tarea: Iniciando la modificación de datos de perfil para el correo: {}", email);

        // Flujo secuencial de interacciones utilizando tus Targets de ProfilePage
        actor.attemptsTo(
                Click.on(ProfilePage.BUTTON_DATA_ACCOUNT_TARGET),
                Click.on(ProfilePage.BUTTON_UPDATE_INFORMATION_TARGET)
        );

        // Condicionales de Clean Code para permitir reutilización si un campo se envía nulo (campo vacío o sin cambios)
        if (firstName != null) {
            log.debug("Modificando campo Nombre con el valor: {}", firstName);
            actor.attemptsTo(Enter.theValue(firstName).into(ProfilePage.INPUT_NAME_TARGET));
        }

        if (email != null) {
            log.debug("Modificando campo Email con el valor: {}", email);
            actor.attemptsTo(Enter.theValue(email).into(ProfilePage.INPUT_EMAIL_TARGET));
        }

        // Finalización del flujo con el guardado
        actor.attemptsTo(
                Click.on(ProfilePage.BUTTON_SAVE_INFORMATION_TARGET)
        );

        log.debug("Formulario de perfil enviado. Esperando procesamiento de cambios...");
    }

    // Builder idéntico al de tu clase ejemplo para mantener consistencia absoluta
    public static class Builder {
        private String firstName;
        private String email;

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public UpdateProfile save() {
            return new UpdateProfile(firstName, email);
        }
    }
}