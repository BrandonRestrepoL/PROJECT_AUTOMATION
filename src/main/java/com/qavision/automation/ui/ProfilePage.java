package com.qavision.automation.ui;

import org.openqa.selenium.By;

public final class ProfilePage {

    private ProfilePage() {
        // Clase utilitaria de constantes de UI
    }

    
    public static final By BUTTON_DATA_ACCOUNT = By.cssSelector(".my-account-navigation .woocommerce-MyAccount-navigation-link--edit-account a");
    public static final Target BUTTON_DATA_ACCOUNT_TARGET = Target.the("Account details button").located(BUTTON_DATA_ACCOUNT);

    // --- Campos del Formulario de Perfil ---
    public static final By BUTTON_UPDATE_INFORMATION = By.cssSelector(".update-info-btn"); // Ajustar ID real de Bon-Bonite
    public static final Target BUTTON_UPDATE_INFORMATION_TARGET = Target.the("Update information button").located(BUTTON_UPDATE_INFORMATION);

    public static final By BUTTON_SAVE_INFORMATION = By.cssSelector(".save-info-btn");
    public static final Target BUTTON_SAVE_INFORMATION_TARGET = Target.the("Save information button").located(BUTTON_SAVE_INFORMATION);

    // --- Envío ---
    public static final By INPUT_NAME = By.name("first_name");
    public static final Target INPUT_NAME_TARGET = Target.the("Name input").located(INPUT_NAME);

    // --- Mensajes de Éxito ---
    public static final By INPUT_EMAIL = By.name("aux_email");
    public static final Target INPUT_EMAIL_TARGET = Target.the("Email input").located(INPUT_EMAIL);
    public static final By SUCCESS_MESSAGE = By.id("profile-message");
    public static final Target SUCCESS_MESSAGE_TARGET = Target.the("Success profile notice").located(SUCCESS_MESSAGE);
}