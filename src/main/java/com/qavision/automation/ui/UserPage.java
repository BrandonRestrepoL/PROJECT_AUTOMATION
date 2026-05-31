package com.qavision.automation.ui;

import org.openqa.selenium.By;

public class UserPage {

    // --- Navegación interna de la vista ---
    // Enlace/Botón que cambia la vista de Login a Registro
    public static final By LINK_REGISTRATE = By.id("show_register");
    public static final Target LINK_REGISTRATE_TARGET = Target.the("Register link").located(LINK_REGISTRATE);

    // --- Campos del Formulario de Registro ---
    public static final By INPUT_CEDULA = By.id("reg_username");
    public static final Target INPUT_CEDULA_TARGET = Target.the("Cedula input").located(INPUT_CEDULA);

    public static final By INPUT_NOMBRE = By.id("first_name");
    public static final Target INPUT_NOMBRE_TARGET = Target.the("Name input").located(INPUT_NOMBRE);

    public static final By INPUT_APELLIDO = By.id("last_name");
    public static final Target INPUT_APELLIDO_TARGET = Target.the("Last name input").located(INPUT_APELLIDO);

    public static final By INPUT_EMAIL = By.id("reg_email");
    public static final Target INPUT_EMAIL_TARGET = Target.the("Email input").located(INPUT_EMAIL);

    public static final By INPUT_PASSWORD = By.id("reg_password");
    public static final Target INPUT_PASSWORD_TARGET = Target.the("Password input").located(INPUT_PASSWORD);

    public static final By INPUT_CONFIRM_PASSWORD = By.id("reg_password2");
    public static final Target INPUT_CONFIRM_PASSWORD_TARGET = Target.the("Confirm password input").located(INPUT_CONFIRM_PASSWORD);

    // --- Checkbox y Envío ---
    // Checkbox de Tratamiento de Datos / Políticas de Privacidad
    public static final By CHECKBOX_PRIVACY_POLICY = By.id("privacy_policy_reg");
    public static final Target CHECKBOX_PRIVACY_POLICY_TARGET = Target.the("Privacy policy checkbox").located(CHECKBOX_PRIVACY_POLICY);
    
    // Botón final para procesar el registro
    public static final By BUTTON_REGISTER = By.name("register");
    public static final Target BUTTON_REGISTER_TARGET = Target.the("Register button").located(BUTTON_REGISTER);
    
    // --- Mensajes de Validación (Para los Sad Paths) ---
    public static final By ERROR_MESSAGE = By.cssSelector(".woocommerce-error, .error, .alert");
    public static final Target ERROR_MESSAGE_TARGET = Target.the("Error message").located(ERROR_MESSAGE);

    // --- Selectores del login ---
    public static final By INPUT_LOGIN_CEDULA = By.id("username");
    public static final Target INPUT_LOGIN_CEDULA_TARGET = Target.the("Login cedula input").located(INPUT_LOGIN_CEDULA);

    public static final By INPUT_LOGIN_PASSWORD = By.id("password");
    public static final Target INPUT_LOGIN_PASSWORD_TARGET = Target.the("Login password input").located(INPUT_LOGIN_PASSWORD);

    public static final By BUTTON_LOGIN = By.name("login");
    public static final Target BUTTON_LOGIN_TARGET = Target.the("Login button").located(BUTTON_LOGIN);
}
