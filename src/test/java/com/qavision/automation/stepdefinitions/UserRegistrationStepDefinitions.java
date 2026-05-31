package com.qavision.automation.stepdefinitions;

import java.util.Random;

import org.junit.jupiter.api.Assertions;

import com.qavision.automation.actors.OnStage;
import com.qavision.automation.questions.CurrentUrlPath;
import com.qavision.automation.questions.TextOf;
import com.qavision.automation.tasks.NavigateToRegister;
import com.qavision.automation.tasks.FillRegistrationForm;
import com.qavision.automation.tasks.OpenTheWeb; // Ajustar según tu task de apertura base
import com.qavision.automation.ui.UserPage;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import lombok.extern.slf4j.Slf4j;
import com.qavision.automation.utils.ConfigReader;

@Slf4j
public class UserRegistrationStepDefinitions {

    private static final Random RANDOM = new Random();
    private static final String[] FIRST_NAMES = { "Arturo", "Valentina", "Camilo", "Isabela", "Andrés", "Lucía",
            "Mateo", "Sofía", "Daniel", "Abril" };
    private static final String[] LAST_NAMES = { "Cárdenas", "Ríos", "Gómez", "Pérez", "López", "Ramírez", "Martínez",
            "Herrera", "Torres", "Santos" };

    @Dado("que el actor se encuentra en la página de inicio de Bon-Bonite")
    public void queElActorSeEncuentraEnLaPaginaDeInicioDeBonBonite() {
        log.info("Step: Inicializando el actor en la página de inicio.");
        OnStage.theActorInTheSpotlight().attemptsTo(
                OpenTheWeb.testingEnvironment());
    }

    @Y("navega hacia la sección de registro en el módulo Account")
    public void navegaHaciaLaSeccionDeRegistroEnElModuloAccount() {
        log.info("Step: Navegando al módulo de registro.");
        OnStage.theActorInTheSpotlight().attemptsTo(
                NavigateToRegister.onThePlatform());
    }

    @Cuando("completa el formulario de registro con datos válidos")
    public void completaElFormularioDeRegistroConDatosValidos() {
        log.info("Step: Diligenciando formulario de registro con datos de prueba.");

        String registrationEmail = "qa_vision_" + System.currentTimeMillis() + "@gmail.com";
        String registrationIdNumber = randomIdNumber();
        String registrationFirstName = randomFirstName();
        String registrationLastName = randomLastName();
        String registrationPassword = "Prueba1!";

        OnStage.theActorInTheSpotlight().attemptsTo(
                FillRegistrationForm.withData()
                        .idNumber(registrationIdNumber)
                        .firstName(registrationFirstName)
                        .lastName(registrationLastName)
                        .email(registrationEmail)
                        .password(registrationPassword)
                        .register());
    }

    @Entonces("debería ser redirigido automáticamente al Dashboard de Mi Cuenta")
    public void deberiaSerRedirigidoAutomaticamenteAlDashboardDeMiCuenta() {
        log.info("Step: Iniciando la validación de redirección comercial al Dashboard.");

        String expectedPath = "/mi-cuenta/orders/";

        // El Actor ejecuta la pregunta y extrae el path real del navegador
        String actualPath = OnStage.theActorInTheSpotlight().asksFor(CurrentUrlPath.value());

        log.debug("Datos de validación de infraestructura -> Esperado: '{}' | Obtenido: '{}'", expectedPath,
                actualPath);

        // Aserción formal del framework
        Assertions.assertEquals(expectedPath, actualPath,
                "¡Error de navegación! El usuario no fue redirigido al panel de órdenes esperado tras el registro.");

        log.info("Step: Validación completada con éxito. El actor se encuentra en el path correcto.");
    }

    private static String randomIdNumber() {
        return randomDigits(10);
    }

    private static String randomFirstName() {
        return randomElement(FIRST_NAMES);
    }

    private static String randomLastName() {
        return randomElement(LAST_NAMES);
    }

    private static String randomElement(String[] array) {
        return array[RANDOM.nextInt(array.length)];
    }

    private static String randomDigits(int length) {
        StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            builder.append(RANDOM.nextInt(10));
        }
        return builder.toString();
    }

    @Cuando("intenta registrarse utilizando un correo electrónico que ya existe")
    public void intentaRegistrarseUtilizandoUnCorreoElectronicoQueYaExiste() {
        log.info("Step: Intentando registrar un usuario con un correo electrónico ya existente en el sistema.");

        // Extracción de datos de prueba desde el archivo .properties usando tu
        // utilitario
        String cedula = ConfigReader.getVariable("test.id");
        String nombre = ConfigReader.getVariable("test.firstname");
        String apellido = ConfigReader.getVariable("test.lastname");
        String email = ConfigReader.getVariable("test.email");
        String password = ConfigReader.getVariable("test.password");

        log.debug("Data extraída para Sad Path -> Cédula: {}, Nombre: {}, Email: {}", cedula, nombre, email);

        // El actor ejecuta la misma tarea de diligenciar el formulario, pero con la
        // data del properties
        OnStage.theActorInTheSpotlight().attemptsTo(
                FillRegistrationForm.withData()
                        .idNumber(cedula)
                        .firstName(nombre)
                        .lastName(apellido)
                        .email(email)
                        .password(password)
                        .register());
    }

    @Y("debería mostrar el mensaje de error que de a entender Este correo ya se encuentra registrado")
    public void deberiaMostrarElMensajeDeError() {
        log.info("Step: Validando la presencia de la alerta");
        
        String fragmentoClave = "cuenta registrada";
        

        String textoAlertaReal = OnStage.theActorInTheSpotlight().asksFor(TextOf.element(UserPage.ERROR_MESSAGE_TARGET));
        
        log.debug("Datos de aserción de UI -> Fragmento esperado: '{}' | Texto real en pantalla: '{}'", fragmentoClave, textoAlertaReal);
        
        Assertions.assertTrue(textoAlertaReal.toLowerCase().contains(fragmentoClave.toLowerCase()),
                String.format("¡Aserción fallida! El mensaje en la interfaz de usuario '%s' no contiene la cadena requerida: '%s'", 
                        textoAlertaReal, fragmentoClave));
        
        log.info("Step: El mensaje de error fue validado correctamente en la interfaz.");
    } 

    @Cuando("ingresa una contraseña que no cumple con las políticas de seguridad")
    public void ingresaUnaContrasenaQueNoCumpleConLasPoliticasDeSeguridad() {
        log.info("Step: Iniciando intento de registro con contraseña débil para evaluar validaciones de frontend.");

        // Generación de datos dinámicos idéntica a tu Happy Path para aislamiento de datos
        String registrationEmail = "qa_vision_" + System.currentTimeMillis() + "@gmail.com";
        String registrationIdNumber = randomIdNumber();
        String registrationFirstName = randomFirstName();
        String registrationLastName = randomLastName();
        
        // Inyección de la contraseña inválida requerida
        String weakPassword = "123456789"; 

        log.debug("Datos inyectados -> Email: {} | Contraseña evaluada: '{}'", registrationEmail, weakPassword);

        // Reutilizamos la misma tarea de negocio inyectando el Sad Path de la contraseña
        OnStage.theActorInTheSpotlight().attemptsTo(
                FillRegistrationForm.withData()
                        .idNumber(registrationIdNumber)
                        .firstName(registrationFirstName)
                        .lastName(registrationLastName)
                        .email(registrationEmail)
                        .password(weakPassword)
                        .register()
        );
    }

    @Entonces("el formulario debería bloquear el envío en el frontend")
    public void elFormularioDeberiaBloquearElEnvioEnElFrontend() {
        log.info("Step: Validando si la infraestructura de frontend bloqueó el envío o la redirección.");

        String forbiddenSuccessPath = "/mi-cuenta/orders/";
        
        // El actor interroga al navegador usando la Question existente
        String actualPath = OnStage.theActorInTheSpotlight().asksFor(CurrentUrlPath.value());

        log.debug("[Aserción Frontend] Path crítico no deseado: '{}' | Path capturado actualmente: '{}'", 
                forbiddenSuccessPath, actualPath);

        // Validamos por el negativo: Si el path actual llegó a 'orders', el bug en la app se manifiesta y la prueba falla
        Assertions.assertNotEquals(forbiddenSuccessPath, actualPath,
                "¡Fallo de seguridad en la aplicación! El sistema permitió el envío del formulario y " +
                "redirigió al panel de éxito utilizando una contraseña débil vulnerando las políticas.");
        
        log.info("Step: Control de flujo exitoso. El navegador no accedió a la URL de finalización.");
    }
}