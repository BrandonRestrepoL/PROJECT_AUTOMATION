package com.qavision.automation.tasks;

import com.qavision.automation.actors.Actor;
import com.qavision.automation.interactions.Click;
import com.qavision.automation.interactions.Enter;
import com.qavision.automation.ui.UserPage;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class FillRegistrationForm implements Task {

    private final String idNumber;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String password;

    public FillRegistrationForm(String idNumber, String firstName, String lastName, String email, String password) {
        this.idNumber = idNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public static Builder withData() {
        return new Builder();
    }

    @Override
    public void performAs(Actor actor) {
        log.info("Tarea: Diligenciando el formulario de registro para el correo: {}", email);

        actor.attemptsTo(
                Enter.theValue(idNumber).into(UserPage.INPUT_CEDULA_TARGET),
                Enter.theValue(firstName).into(UserPage.INPUT_NOMBRE_TARGET),
                Enter.theValue(lastName).into(UserPage.INPUT_APELLIDO_TARGET),
                Enter.theValue(email).into(UserPage.INPUT_EMAIL_TARGET),
                Enter.theValue(password).into(UserPage.INPUT_PASSWORD_TARGET),
                Enter.theValue(password).into(UserPage.INPUT_CONFIRM_PASSWORD_TARGET),
                Click.on(UserPage.CHECKBOX_PRIVACY_POLICY_TARGET),
                Click.on(UserPage.BUTTON_REGISTER_TARGET)
        );

        log.debug("Formulario enviado. Esperando respuesta del servidor...");
    }

    public static class Builder {
        private String idNumber;
        private String firstName;
        private String lastName;
        private String email;
        private String password;

        public Builder idNumber(String idNumber) { this.idNumber = idNumber; return this; }
        public Builder firstName(String firstName) { this.firstName = firstName; return this; }
        public Builder lastName(String lastName) { this.lastName = lastName; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder password(String password) { this.password = password; return this; }

        public FillRegistrationForm register() {
            return new FillRegistrationForm(idNumber, firstName, lastName, email, password);
        }
    }
}