package com.qavision.automation.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import java.time.Duration;

public final class DriverFactory {

    private DriverFactory() {
        // Clase utilitaria
    }

    /**
     * Inicializa y configura el WebDriver basado en el navegador solicitado.
     * Integra WebDriverManager para que no tengas que descargar ejecutables
     * manualmente.
     */
    public static WebDriver createDriver(String browser) {
        WebDriver driver;

        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");
                options.addArguments("--remote-allow-origins=*");
                options.addArguments("--incognito");
                options.addArguments("--disable-popup-blocking");                                                
                options.addArguments("--disable-notifications"); 
                options.setCapability("se:bidiEnabled", false);

                driver = new ChromeDriver(options);
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                driver.manage().window().maximize();
                break;

            default:
                throw new IllegalArgumentException("Navegador no soportado: " + browser);
        }

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));

        return driver;
    }
}
