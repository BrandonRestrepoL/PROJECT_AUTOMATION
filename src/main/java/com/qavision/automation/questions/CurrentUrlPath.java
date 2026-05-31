package com.qavision.automation.questions;

import com.qavision.automation.abilities.BrowseTheWeb;
import com.qavision.automation.actors.Actor;
import lombok.extern.slf4j.Slf4j;
import java.net.URI;
import java.net.URISyntaxException;

@Slf4j
public class CurrentUrlPath implements Question<String> {

    public static CurrentUrlPath value() {
        return new CurrentUrlPath();
    }

    @Override
    public String answeredBy(Actor actor) {
        log.info("Question: Verificando el path de la URL actual en el navegador.");
        
        // Extraemos el driver utilizando la habilidad del actor
        var driver = BrowseTheWeb.as(actor).getDriver();
        String fullUrl = driver.getCurrentUrl();
        log.debug("URL completa obtenida del navegador: {}", fullUrl);

        try {
            // Convertimos a URI para extraer limpiamente el path (ej: /mi-cuenta/orders/)
            URI uri = new URI(fullUrl);
            String path = uri.getPath();
            log.debug("Path extraído exitosamente de la URL: {}", path);
            return path;
        } catch (URISyntaxException e) {
            log.error("Error al parsear la URL actual del navegador: {}", fullUrl, e);
            return "";
        }
    }
}