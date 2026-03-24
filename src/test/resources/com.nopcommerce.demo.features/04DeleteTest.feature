@FeatureDelete
Feature: Prueba modulo de Borrado de cuentas
  Escenarios de prueba para el proceso de eliminar una cuanta
  1 escenarios exitoso

  @DeleteTestEsce1
  Scenario: Validar ingreso exitoso a cuenta usuario
    Given Un usuario ingresa a la pagina principal de automationexercise.com
    When selecciona la opcion de SignupLogin
    Then carga la pagina de SignupLogin
    When ingresa campo de correo login "correocristian@email.com" en pagina de SignupLogin
    When ingresa campo de contrasena "cris12345" en pagina de SignupLogin
    And hace clic en el boton de Login
    Then logra ingresar a la cuenta usuario
    When selecciono eliminar cuenta
    Then se visualiza confirmacion de la eliminacion de la cuenta