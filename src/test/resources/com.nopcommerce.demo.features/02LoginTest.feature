@FeatureLogin
Feature: Prueba modulo de Login
  Escenarios de prueba para la pagina de Login,
  3 escenarios (1 login exitoso, 2 login fallido)

  @LoginTestEsce1
  Scenario Outline: Validar intento de ingreso a cuenta usuario con dato incorrecto
    Given Un usuario ingresa a la pagina principal de automationexercise.com
    When selecciona la opcion de SignupLogin
    Then carga la pagina de SignupLogin
    When ingresa campo de correo login "<email>" en pagina de SignupLogin
    When ingresa campo de contrasena "<password>" en pagina de SignupLogin
    And hace clic en el boton de Login
    Then no logra ingresar a la cuenta usuario por dato incorrecto

    Examples:
      | email                      | password       |
      | correoinvalido@correos.com | cris12345      |
      | correocristian@email.com   | passinvalid123 |

  @LoginTestEsce2
  Scenario: Validar ingreso exitoso a cuenta usuario
    Given Un usuario ingresa a la pagina principal de automationexercise.com
    When selecciona la opcion de SignupLogin
    Then carga la pagina de SignupLogin
    When ingresa campo de correo login "correocristian@email.com" en pagina de SignupLogin
    When ingresa campo de contrasena "cris12345" en pagina de SignupLogin
    And hace clic en el boton de Login
    Then logra ingresar a la cuenta usuario
    Then hacer logout login