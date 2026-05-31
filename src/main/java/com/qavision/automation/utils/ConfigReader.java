package com.qavision.automation.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public final class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException("No se pudo encontrar el archivo config.properties en resources");
            }
            properties.load(input);
        } catch (IOException ex) {
            throw new IllegalStateException("Error al cargar la configuración del entorno", ex);
        }
    }

    private ConfigReader() {
        // Clase utilitaria
    }

    public static String getVariable(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new IllegalArgumentException("La variable de entorno '" + key + "' no está definida.");
        }
        return value;
    }

    static {
        String propertiesFile = "config.properties";
        log.info("Utility: Cargando archivo de propiedades globales: {}", propertiesFile);
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(propertiesFile)) {
            if (input == null) {
                log.error("No se pudo encontrar el archivo {}", propertiesFile);
                throw new RuntimeException("Archivo de configuración no encontrado: " + propertiesFile);
            }
            properties.load(input);
            log.debug("Propiedades cargadas en memoria correctamente.");
        } catch (IOException ex) {
            log.error("Error crítico al leer el archivo de propiedades", ex);
            throw new RuntimeException("Error al cargar configuraciones", ex);
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            log.warn("La propiedad requerida '{}' no está definida en el archivo de configuración.", key);
        }
        return value;
    }
}