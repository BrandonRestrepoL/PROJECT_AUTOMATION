# QA Vision Automation

## Presentación del proyecto

`QA Vision Automation` es un framework de pruebas automatizadas diseñado para validar el flujo funcional de la plataforma Bon-Bonite. El proyecto combina BDD, automatización web y reporting avanzado para entregar una solución robusta de verificación de calidad.

### ¿Qué resuelve?

- Automatiza escenarios de registro, login, perfil de usuario y compra.
- Genera reportes visuales con Allure.
- Facilita el mantenimiento de pruebas usando patrones de Page Object y tareas reutilizables.
- Proporciona una base estable para ampliar pruebas UI y de negocio.

## Por qué este proyecto importa

- Permite ejecutar pruebas de extremo a extremo en un ambiente controlado.
- Reduce el esfuerzo manual al validar flujos críticos del negocio.
- Acelera la detección de regresiones en el frontend.
- Integra fácilmente con CI/CD gracias a Maven y generación de reportes Allure.

## Principales características

- BDD con Cucumber: escenarios legibles en español dentro de `src/test/resources/features`
- Selenium WebDriver para interacción de UI
- WebDriverManager para administración automática de drivers
- JUnit 5 para ejecución de pruebas y soporte de concurrencia
- Reportes Allure para trazabilidad visual de resultados
- Soporte para Chrome y Firefox mediante `DriverFactory`
- Retry aplicado en apertura de la página y acciones sensibles

## Tecnologías usadas

- Java 21
- Maven
- Selenium 4.25.0
- Cucumber 7.18.0
- JUnit 5.11.0
- WebDriverManager 5.9.2
- Rest-Assured 5.5.0
- Allure 2.29.0
- Lombok 1.18.34
- SLF4J + Logback 1.5.8

## Estructura del proyecto

- `pom.xml`: definición del proyecto, dependencias y plugins.
- `src/main/java`: implementación del framework, utilidades, page objects y tareas.
- `src/test/java`: definiciones de pasos, hooks y pregunta/respuesta del modelo BDD.
- `src/test/resources/features`: escenarios escritos en Gherkin.
- `target/`: compilación y resultados de prueba.
- `allure-results/`: resultados generados para reporte Allure.

## Configuración desde el `pom.xml`

Los elementos clave en `pom.xml` son:

- **Dependencias de prueba**: `junit-jupiter`, `cucumber-java`, `selenium-java`, `allure-junit5`.
- **Plugins**:
  - `maven-compiler-plugin` para Java 21.
  - `maven-surefire-plugin` con ejecución paralela y propiedades de Allure.
  - `allure-maven` para generar y servir reportes.
- **Datos de artefacto**:
  - `groupId`: `com.qavision`
  - `artifactId`: `qa-vision-automation`
  - `version`: `1.0-SNAPSHOT`

## Cómo ejecutar

### 1. Ejecutar todas las pruebas

```bash
mvn clean test
```

### 2. Ejecutar pruebas con logs simples

```bash
mvn test -Dlog.level=INFO
```

### 3. Generar reporte Allure y abrirlo

```bash
mvn allure:serve
```

### 4. Ejecutar un caso o tag específico

Usa los tags en los features o ajusta la configuración de Cucumber en el runner. Por ejemplo, para ejecutar solo un tag específico:

```bash
mvn test -Dcucumber.filter.tags="@SadPath"
```

## Configuración y datos de prueba

La configuración de ejecución se gestiona mediante un archivo `config.properties`, que define las variables de ambiente y los datos de prueba.

### Archivo de configuración

Se espera un archivo `config.properties` en `src/test/resources/`. Alternativamente, puede copiarse el ejemplo `config.properties.example` y actualizarse con los valores del entorno de ejecución.

### Propiedades principales

- `environments.target.url`: URL base de la aplicación de pruebas.
- `test.id`: número de identificación o usuario de prueba.
- `test.firstname`: nombre de prueba para registro.
- `test.lastname`: apellido de prueba para registro.
- `test.email`: correo electrónico válido para pruebas de registro.
- `test.password`: contraseña utilizada en los flujos de login y registro.
- `test.duplicate.email`: correo duplicado usado para validar el escenario de error de registro.
- `test.new.name`: nombre nuevo usado en el escenario de edición de perfil.


### Consejo de seguridad

No deben subirse credenciales ni datos reales al repositorio. El archivo `config.properties` debe mantenerse fuera del control de versiones, usando `config.properties.example` como plantilla de referencia.

## Recomendaciones de uso

- Revisa los archivos `.feature` para entender los escenarios disponibles.
- Usa `ConfigReader` para pruebas parametrizadas y evitar datos hardcode.
- Verifica los logs de `logback` para depurar fallos.
- Apoya la evolución del framework agregando nuevas tareas en `src/main/java/com/qavision/automation/tasks`.

## ¿Cómo extiendo el proyecto?

1. Agrega un nuevo escenario en `src/test/resources/features`.
2. Crea los targets necesarios en el paquete `ui`.
3. Añade la lógica de interacción en `tasks` o `interactions`.
4. Implementa la verificación en `questions`.

## Resultado esperado

Este repositorio ofrece un framework de pruebas listo para demostrar:

- flujos de usuario reales,
- integración entre BDD y Selenium,
- reporting profesional con Allure,
- ejecución reproducible con Maven.

--- 
