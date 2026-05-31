package com.qavision.automation.hooks;

import com.qavision.automation.abilities.BrowseTheWeb;
import com.qavision.automation.actors.OnStage;
import com.qavision.automation.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure; 
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.ByteArrayInputStream;

@Slf4j
public class Hooks {

    private WebDriver driver;

    @Before
    public void setUp() {
        log.info("Cucumber Hooks: Configurando el navegador para el escenario...");
        driver = DriverFactory.createDriver("chrome");
        OnStage.theActorCalled("Brandon").can(BrowseTheWeb.with(driver));
    }

    @After
    public void tearDown(Scenario scenario) { 
        log.info("Cucumber Hooks: Iniciando fase de post-condición para el escenario: '{}'", scenario.getName());
        
        if (scenario.isFailed() && driver != null) {
            log.warn("Cucumber Hooks: Escenario fallido. Capturando evidencia visual para Allure...");
            try {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Captura de pantalla - Error en el flujo", new ByteArrayInputStream(screenshot));
                log.info("Cucumber Hooks: Evidencia visual adjuntada con éxito al reporte de Allure.");
            } catch (Exception e) {
                log.error("Cucumber Hooks: Error al capturar pantalla para Allure: {}", e.getMessage());
            }
        }
        
        log.info("Cucumber Hooks: Limpiando el entorno y cerrando WebDriver...");
        if (driver != null) {
            try {
                driver.quit();
                log.info("WebDriver cerrado exitosamente.");
            } catch (Exception e) {
                log.error("Error al cerrar WebDriver", e);
            }
        }
        OnStage.drawTheCurtain();
    }
}