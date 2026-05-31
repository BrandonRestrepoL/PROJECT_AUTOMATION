package com.qavision.automation.ui;

import org.openqa.selenium.By;

public class HomePage {
    // Ícono de usuario en la barra superior (Header)
    public static final By ICON_USER = By.id("toggle-account-menu");
    public static final Target ICON_USER_TARGET = Target.the("User icon").located(ICON_USER);
}