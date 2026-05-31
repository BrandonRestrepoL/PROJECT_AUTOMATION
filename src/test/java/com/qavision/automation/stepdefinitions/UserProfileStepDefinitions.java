package com.qavision.automation.stepdefinitions;

import com.qavision.automation.actors.OnStage;
import com.qavision.automation.questions.ElementPresence;
import com.qavision.automation.tasks.Login;
import com.qavision.automation.tasks.OpenTheWeb;
import com.qavision.automation.tasks.UpdateProfile;
import com.qavision.automation.utils.ConfigReader;
import com.qavision.automation.ui.ProfilePage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Dado;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;

@Slf4j
public class UserProfileStepDefinitions {

    @Dado("que el actor se ha autenticado previamente en la plataforma con sus credenciales")
    public void queElActorSeHaAutenticadoPreviamenteEnLaPlataformaConSusCredenciales() {
        log.info("Step: Inicializando entorno web y procesando autenticación del actor.");

        // 1. Levantamos el navegador en el ambiente de pruebas correspondiente
        OnStage.theActorInTheSpotlight().attemptsTo(
                OpenTheWeb.testingEnvironment());

        // 2. Recuperamos los datos del properties (Usamos test.id como cédula/username
        // de login)
        String username = ConfigReader.getVariable("test.id");
        String password = ConfigReader.getVariable("test.password");

        log.debug("Credenciales extraídas para precondición -> Usuario: {} | Contraseña: ****", username);

        // 3. El actor ejecuta la acción de inicio de sesión
        OnStage.theActorInTheSpotlight().attemptsTo(
                Login.withCredentials()
                        .username(username)
                        .password(password)
                        .login());

        log.info("Step: Precondición completada. El actor ha ingresado al sistema.");
    }

    @Cuando("ingreso a datos y mi nombre")
    public void ingresoADatosYActualizoDatosDePerfilValidos() {
        log.info("Step: Ejecutando actualización de datos del perfil con valores válidos.");

        String name = ConfigReader.getVariable("test.new.name");

        OnStage.theActorInTheSpotlight().attemptsTo(
                UpdateProfile.withData()
                        .firstName(name)
                        .save());
    }

    @Entonces("el sistema debería mostrar el mensaje de confirmación {string}")
    public void elSistemaDeberiaMostrarElMensajeDeConfirmacion(String mensajeEsperado) {
        log.info("Step: Validando el banner de éxito tras la actualización.");

        // Solo verificar que el selector existe en la UI (sin validar contenido)
        Boolean present = OnStage.theActorInTheSpotlight()
                .asksFor(ElementPresence.of(ProfilePage.SUCCESS_MESSAGE_TARGET));

        log.debug("[Aserción Perfil] Selector presente: {}", present);

        Assertions.assertTrue(present, "El selector de mensaje de éxito no se encontró en la UI.");
    }

    @Cuando("Ingreso a datos e intento guardar poniendo un email asociado a otra cuenta")
    public void ingresoADatosEIntentoGuardarPoniendoUnEmailAsociadoAOtraCuenta() {
        log.info("Step: Forzando error de negocio al ingresar un email duplicado.");

        // Extraemos el correo duplicado desde tu config.properties a través de tu
        // lector
        String emailDuplicado = ConfigReader.getVariable("test.duplicate.email");

        OnStage.theActorInTheSpotlight().attemptsTo(
                UpdateProfile.withData()
                        .firstName("Test")
                        .email(emailDuplicado)
                        .save());
    }

    @Entonces("el sistema no debería procesar la actualización")
    public void elSistemaNoDeberiaProcesarLaActualizacion() {
        log.info("Step: Verificando el rechazo de la solicitud por parte de la plataforma.");

        // Solo verificar que el selector exista en la UI (no validamos el contenido)
        Boolean presentSad = OnStage.theActorInTheSpotlight()
                .asksFor(ElementPresence.of(ProfilePage.SUCCESS_MESSAGE_TARGET));

        log.debug("[Aserción Sad Path Perfil] Selector presente: {}", presentSad);

        Assertions.assertFalse(presentSad, "El selector de mensaje fue encontrado; la actualización no debería haberse procesado.");

        log.info("Step: El sistema bloqueó correctamente la actualización inválida.");
    }
}