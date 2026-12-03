Feature: Flujo completo en OrangeHRM

  Scenario: Login exitoso
    Given que el usuario se encuentra en la página de login de OrangeHRM
    When ingresa credenciales válidas con usuario "Admin" y contraseña "admin123"
    Then debe visualizar el Dashboard

  Scenario: Buscar empleado
    Given que el usuario ha iniciado sesión con usuario "Admin" y contraseña "admin123"
    When navega al módulo PIM
    And busca el empleado con nombre "John"
    Then se deben mostrar resultados de la búsqueda en PIM

  Scenario: Flujo completo E2E
    Given que el usuario ha iniciado sesión con usuario "Admin" y contraseña "admin123"
    When navega al módulo PIM
    And busca el empleado con nombre "John"
    And cierra sesión en la aplicación
    Then debe regresar a la página de login