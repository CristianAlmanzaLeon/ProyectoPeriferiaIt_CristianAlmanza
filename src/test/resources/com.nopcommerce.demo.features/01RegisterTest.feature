@FeatureRegister
Feature: Prueba modulo de registro
  Escenarios de prueba para la pagina de registro,
  3 escenarios aprobados y 1 rechazado.

  @RegisTestEsce1
  Scenario Outline: Validar intento de registro sin ingresar un campo obligatorio
    Given Un usuario ingresa a la pagina principal de automationexercise.com
    When selecciona la opcion de SignupLogin
    Then carga la pagina de SignupLogin
    When ingresa campo de nombre "<name>" en pagina de SignupLogin
    When ingresa campo de correo nuevo "<email>" en pagina de SignupLogin
    And hace clic en el boton de Signup
    Then carga pagina de formulario de Registro
    When selecciona el genero "<title>" en pagina de Registro
    When ingresa campo de contrasena "<password>" en pagina de Registro
    When selecciona fecha de nacimiento en pagina de Registro
    When ingresa campo de nombre "<name>" en pagina de Registro
    When ingresa campo de apellido "<lastName>" en pagina de Registro
    When ingresa campo de direccion "<address>" en pagina de Registro
    When selecciona pais "<country>" en pagina de Registro
    When ingresa estado "<state>" en pagina de Registro
    When ingresa ciudad "<city>" en pagina de Registro
    When ingresa zipcode "<zipcode>" en pagina de Registro
    When ingresa numero celular "<mobileNumber>" en pagina de Registro
    And hace clic en el boton de Create Account
    Then no se crea registro del nuevo ususario

    Examples:
      | title | name     | email                | password    | lastName | address            | country | state   | city    | zipcode | mobileNumber |
      | Mr    | Cristian | correotest1@test.com | contra12345 | Almanza  | Centro abajo Cll 1 | Canada  |         | Toronto | M3C     | 3258745695   |
      | Mrs   | Cristian | correotest2@test.com | contra12345 | Almanza  |                    | Canada  | Ontario | Toronto | M3C     | 3258745695   |

  @RegisTestEsce2
  Scenario: Validar registro exitoso de usuario
    Given Un usuario ingresa a la pagina principal de automationexercise.com
    When selecciona la opcion de SignupLogin
    Then carga la pagina de SignupLogin
    When ingresa campo de nombre "Cristian Test3" en pagina de SignupLogin
    When ingresa campo de correo nuevo "correocristian@email.com" en pagina de SignupLogin
    And hace clic en el boton de Signup
    Then carga pagina de formulario de Registro
    When selecciona el genero "Mr" en pagina de Registro
    When ingresa campo de contrasena "cris12345" en pagina de Registro
    When selecciona fecha de nacimiento en pagina de Registro
    When ingresa campo de nombre "Cristian J" en pagina de Registro
    When ingresa campo de apellido "Almanza L" en pagina de Registro
    When ingresa campo de direccion "Central Cll3 bloque 2" en pagina de Registro
    When selecciona pais "Canada" en pagina de Registro
    When ingresa estado "Ontario" en pagina de Registro
    When ingresa ciudad "Toronto" en pagina de Registro
    When ingresa zipcode "M3C" en pagina de Registro
    When ingresa numero celular "3258745695" en pagina de Registro
    And hace clic en el boton de Create Account
    Then se crea registro del nuevo ususario
    Then hacer logout registro

  @RegisTestEsce3
  Scenario: Validar escenario debe quedar fallido
    Given Un usuario ingresa a la pagina principal de automationexercise.com
    When selecciona la opcion de SignupLogin
    Then carga la pagina de SignupLogin
    When ingresa campo de nombre "Cristian" en pagina de SignupLogin
    When ingresa campo de correo nuevo "correocristian4@email.com" en pagina de SignupLogin
    And hace clic en el boton de Signup
    Then carga pagina de formulario de Registro
    When selecciona el genero "Mr" en pagina de Registro
    When ingresa campo de contrasena "cris12345" en pagina de Registro
    When selecciona fecha de nacimiento en pagina de Registro
    When ingresa campo de nombre "Cristian J" en pagina de Registro
    When ingresa campo de apellido "Almanza L" en pagina de Registro
    When ingresa campo de direccion "Central Cll3 bloque 2" en pagina de Registro
    And hace clic en el boton de Create Account
    Then se crea registro del nuevo ususario