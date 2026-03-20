# Constitution: AUTO_FRONT_SCREENPLAY

Este documento establece principios obligatorios para automatización Front con Screenplay en CyberGuard System.

## Principios Fundamentales

1. **Patrón Screenplay estricto**
    - El comportamiento se modela como Actor + Tasks + Interactions + Questions.
    - No trasladar lógica de negocio a Step Definitions.

2. **Responsabilidad única por capa**
    - `Tasks`: objetivos de negocio (ej. iniciar sesión, registrar amenaza).
    - `Interactions`: acciones UI atómicas.
    - `Questions`: verificación de estado observable.
    - `UI Targets`: mapeo único de localizadores.

3. **Alta cohesión y bajo acoplamiento**
    - Reutilizar `Task` de login para precondiciones.
    - Evitar lógica duplicada entre escenarios.
    - Step Definitions deben ser declarativos.

4. **Clean Code y legibilidad ejecutiva**
    - Nombres semánticos orientados al negocio.
    - Sin código comentado, sin sleeps fijos.
    - Esperas explícitas para estabilidad.

5. **Evidencia y trazabilidad**
    - Capturas con `serenity.take.screenshots = "BEFORE_AND_AFTER_EACH_STEP"`.
    - Evidencia por paso en reporte Serenity.

## Definition of Done

- Se ejecutan 2 escenarios nuevos (no repetidos de POM).
- Flujo positivo y negativo pasan de forma aislada.
- Reporte Serenity completo en `target/site/serenity/index.html`.
