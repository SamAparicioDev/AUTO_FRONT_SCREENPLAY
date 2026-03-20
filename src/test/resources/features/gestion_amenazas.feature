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