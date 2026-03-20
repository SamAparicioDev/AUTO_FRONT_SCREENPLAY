# Plan: AUTO_FRONT_SCREENPLAY

Plan operativo para construir y ejecutar automatización Front-End con Screenplay.

## 1) Precondiciones

- Java 17+ y Gradle.
- Docker y Docker Compose.
- Navegador para pruebas UI (Chrome/Chromium).

## 2) Levantar sistema bajo prueba

Desde raíz del monorepo:

```bash
docker compose up -d --build
docker compose ps
```

Validar:
- UI en `http://localhost:4200`
- API health en `http://localhost:3000/health`

## 3) Configuración del proyecto de pruebas

1. Dependencias Serenity Screenplay + Cucumber.
2. Configurar `serenity.conf`:
   - `webdriver.base.url = "http://localhost:4200"`
   - `serenity.take.screenshots = "BEFORE_AND_AFTER_EACH_STEP"`

## 4) Implementación

1. Crear feature de `spec.md`.
2. Implementar `Tasks`, `Questions`, `Targets`, `StepDefinitions`, `Runner`.
3. Ejecutar pruebas y estabilizar esperas.

## 5) Ejecución

En `AUTO_FRONT_SCREENPLAY`:

```bash
./gradlew clean test aggregate
```

## 6) Resultado esperado

- 2 escenarios ejecutados (positivo/negativo).
- Reporte en `target/site/serenity/index.html` con capturas por paso.
