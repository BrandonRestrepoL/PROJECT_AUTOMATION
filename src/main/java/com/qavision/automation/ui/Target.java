package com.qavision.automation.ui;

import com.qavision.automation.utils.ScrollUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public final class Target {

    private final String name;
    private final By locator;
    private static final long DEFAULT_TIMEOUT_SECONDS = 10;

    private Target(String name, By locator) {
        this.name = name;
        this.locator = locator;
    }

    public static TargetBuilder the(String name) {
        return locator -> new Target(name, locator);
    }

    public WebElement resolveFor(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS));
        
        logDebug("Esperando explícitamente que el elemento '%s' esté presente en el DOM...", this.name);
                
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(this.locator));
        
        try {            
            ScrollUtils.toElementCenter(driver, element);
                        
            wait.until(ExpectedConditions.elementToBeClickable(element));
            
        } catch (WebDriverException e) {
            System.err.println("Aviso: Error de sincronización/scroll transicional en " + this.name + ": " + e.getMessage());
        }
        
        return element;
    }

    @Override
    public String toString() {
        return this.name;
    }

    @FunctionalInterface
    public interface TargetBuilder {
        Target located(By locator);
    }

    public By getLocator() {
        return this.locator;
    }

    public String getName() {
        return this.name;
    }
    
    // Helper simulado de log en caso de que uses SLF4J, si no, puedes removerlo o usar System.out
    private void logDebug(String message, Object... args) {
        // org.slf4j.LoggerFactory.getLogger(Target.class).debug(String.format(message, args));
    }
}