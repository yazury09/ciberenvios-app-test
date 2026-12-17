@login
Feature: Inicio de sesión

  Background:
    Given que Ana abre CiberEnvíos

  Scenario: Ingreso exitoso
    When inicia sesión con el usuario "ana" y la contraseña "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  Scenario Outline: Validaciones del inicio de sesión
    When inicia sesión con el usuario "<usuario>" y la contraseña "<clave>"
    Then debería ver el mensaje de error "<mensaje>"
    And debería seguir en el login

    Examples:
      | usuario | clave       | mensaje                      |
      |         | Cibertec123 | El usuario es obligatorio    |
      | ana     |             | La contraseña es obligatoria |
      | ana     | Clave999    | Credenciales inválidas       |