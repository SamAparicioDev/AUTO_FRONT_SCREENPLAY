# Specification: AUTO_FRONT_SCREENPLAY

Especificación funcional de escenarios Front-End con Screenplay, independientes de los usados en POM.

## Objetivo

Validar que un administrador pueda reportar amenazas desde UI y que el sistema responda correctamente ante payload inválido.

## Datos de prueba

- Usuario admin: `admin@cyberguard.com`
- Password admin: `AdminSofka123456`
- Tipo válido: `malware`
- Severidad válida: `high`
- IP de origen válida: `192.168.1.100`
- URL base UI: `http://localhost:4200`

## Feature

```gherkin
Feature: Gestión de Amenazas con Screenplay
  Como administrador de seguridad
  Quiero reportar amenazas en la plataforma
  Para activar el flujo operativo de monitoreo

  @ui @screenplay @positive
  Scenario: Registro exitoso de una amenaza válida
    Given que el administrador inicia sesión en CyberGuard
    When registra una amenaza con tipo "malware", severidad "high" e IP origen "192.168.1.100"
    Then el sistema confirma el registro de la amenaza
    And la amenaza aparece en la vista de alertas

  @ui @screenplay @negative
  Scenario: Rechazo de reporte con severidad faltante
    Given que el administrador inicia sesión en CyberGuard
    When intenta registrar una amenaza sin severidad
    Then el sistema muestra validación de campo obligatorio
    And no se registra una nueva amenaza
```

## Criterios de aceptación

1. Los escenarios no deben replicar los de POM.
2. Se debe reutilizar Task de login como precondición.
3. Debe existir verificación observable del resultado (Question).
4. Reporte Serenity con evidencia visual por paso.
