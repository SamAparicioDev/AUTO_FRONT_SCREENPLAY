# Proyecto de Automatización: Front-End con Screenplay

Este documento contiene las especificaciones para automatizar las pruebas del flujo de reporte de amenazas del proyecto **CyberGuard System** utilizando el patrón **Screenplay**.

---

## 1. Contexto del Negocio

CyberGuard System es una plataforma de ciberseguridad para el reporte y notificación de amenazas en tiempo real. Este proyecto se enfoca en validar la capacidad de un administrador para registrar nuevas amenazas.

---

## 2. Configuración del Entorno de Pruebas

Antes de ejecutar las pruebas, el sistema CyberGuard debe estar en funcionamiento.

-   **URL de la Aplicación (Frontend):** `http://localhost:4200`

### Pasos para Levantar el Entorno

1.  En la raíz del proyecto `cyberguard-system`, ejecuta:
    ```bash
    docker-compose up -d --build
    ```
2.  Verifica que los contenedores estén activos con `docker-compose ps`.

---

## 3. Casos de Prueba a Implementar

**Objetivo:** Validar la funcionalidad de reporte de amenazas.

### Escenario 1: Flujo Positivo
-   **ID del Caso Base:** Derivado de `HU-003`
-   **Nombre:** Registro exitoso de una nueva amenaza de seguridad.
-   **Gherkin (`gestion_amenazas.feature`):**
    ```gherkin
    Feature: Gestión de Amenazas con Screenplay

      Scenario: Registro exitoso de una nueva amenaza
        Given que el administrador se ha autenticado en el sistema
        When registra una nueva amenaza de tipo "malware" y severidad "high"
        Then la nueva amenaza debería aparecer en la lista de alertas en tiempo real
    ```

### Escenario 2: Flujo Negativo
-   **ID del Caso Base:** Derivado de `HU-003`
-   **Nombre:** Intento de registro de amenaza con datos inválidos.
-   **Gherkin (`gestion_amenazas.feature`):**
    ```gherkin
    Feature: Gestión de Amenazas con Screenplay

      Scenario: Intento de registro de amenaza con datos inválidos
        Given que el administrador se ha autenticado en el sistema
        When intenta registrar una amenaza sin especificar la severidad
        Then debería ver un mensaje de error indicando que los campos son obligatorios
    ```

---

## 4. Datos de Prueba

### Credenciales de Usuario
-   **Usuario:** `admin@cyberguard.com`
-   **Contraseña:** `AdminSofka123456`

### Payload de Amenaza (Referencia)
Para el flujo positivo, se deben usar datos que cumplan con la estructura del sistema, como por ejemplo:
- **Tipo:** `malware`
- **Severidad:** `high`
- **IP Origen:** `192.168.1.100`
- **Descripción:** "Amenaza de prueba registrada por automatización."

---

## 5. Implementación realizada

Se implementó la solución con patrón Screenplay y separación por capas:

- `src/test/resources/features/gestion_amenazas.feature`
- `src/test/resources/serenity.conf`
- `src/test/java/com/cyberguard/screenplay/ui`
- `src/test/java/com/cyberguard/screenplay/interactions`
- `src/test/java/com/cyberguard/screenplay/tasks`
- `src/test/java/com/cyberguard/screenplay/questions`
- `src/test/java/com/cyberguard/screenplay/stepdefinitions`
- `src/test/java/com/cyberguard/screenplay/runners/TestRunner.java`
- Configuración Gradle en `build.gradle` y `settings.gradle`

---

## 6. Instrucciones de Ejecución

Dentro de este directorio (`AUTO_FRONT_SCREENPLAY`), ejecuta el siguiente comando para correr las pruebas y generar el reporte:

```bash
./gradlew clean test aggregate
```

El reporte de Serenity BDD se encontrará en `target/site/serenity/`.

> Si aún no existe `gradlew` en el proyecto, instala Gradle y ejecuta `gradle clean test aggregate`, o genera el wrapper con `gradle wrapper`.
