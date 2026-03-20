# Tasks: AUTO_FRONT_SCREENPLAY

Este documento desglosa las tareas de implementación necesarias para completar la automatización del flujo de reporte de amenazas con Screenplay.

## Tareas de Implementación

1. **Configurar proyecto base**
    - [x] Inicializar Gradle Java.
    - [x] Agregar Serenity Screenplay + WebDriver + Cucumber.
    - [x] Configurar `src/test/resources/serenity.conf`:
      - [x] `webdriver.base.url = "http://localhost:4200"`
      - [x] `serenity.take.screenshots = "BEFORE_AND_AFTER_EACH_STEP"`

2. **Definir estructura de paquetes**
    - [x] `tasks`, `questions`, `interactions`, `ui`, `stepdefinitions`, `runners`.
    - [x] `features/gestion_amenazas.feature`.

3. **Feature y tags**
    - [x] Implementar escenarios de `spec.md`.
    - [x] Etiquetar con `@positive`, `@negative`, `@screenplay`.

4. **UI Targets**
    - [x] Crear Targets de login y formulario de amenaza.
    - [x] Crear Targets de confirmación/alerta/error.

5. **Tasks (SRP)**
    - [x] `IniciarSesion`.
    - [x] `RegistrarAmenazaValida`.
    - [x] `RegistrarAmenazaSinSeveridad`.

6. **Questions**
    - [x] `ConfirmacionDeRegistroVisible`.
    - [x] `ErrorDeValidacionVisible`.

7. **Step Definitions**
    - [x] Mapear Given/When/Then a Tasks + Questions.
    - [x] Mantener Steps declarativos sin lógica UI interna.

8. **Runner y ejecución**
    - [x] Crear `TestRunner` Cucumber + Serenity.
    - [x] Ejecutar `./gradlew clean test aggregate`.

9. **Criterios de calidad**
    - [x] Sin sleeps fijos.
    - [x] Sin código comentado.
    - [x] Escenarios independientes.
    - [x] Reporte Serenity con capturas por paso.

## Estado de ejecución

- Ejecución validada con `./gradlew test` y `./gradlew clean test aggregate`.
- Reporte disponible en `target/site/serenity/index.html`.
