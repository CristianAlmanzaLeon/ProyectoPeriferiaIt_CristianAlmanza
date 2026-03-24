@FeatureBuy
Feature: Prueba modulo de Compras
  Escenarios de prueba para el proceso de compras
  1 escenarios exitoso

  @BuyTestEsce1
  Scenario: Validar ingreso exitoso a cuenta usuario
    Given Un usuario ingresa a la pagina principal de automationexercise.com
    When selecciona la opcion de SignupLogin
    Then carga la pagina de SignupLogin
    When ingresa campo de correo login "correocristian@email.com" en pagina de SignupLogin
    When ingresa campo de contrasena "cris12345" en pagina de SignupLogin
    And hace clic en el boton de Login
    Then logra ingresar a la cuenta usuario
    When selecciona visaulizar producto
    Then carga la pagina de detalles del producto
    When ingresa la cantidad
    And selecciona la opcion de agregar al carrito de compras
    Then se confirma que el producto fue agregado al carrito de compras
    When selecciona la opcion ver carta
    Then se visualiza el carrito de compras
    When procede a seleccionar la opcion de Checkout
    Then se visualizan los detalles de la compra
    When selecciona generar orden
    Then se evidencia formaulario para el metodo de pago
    When ingresan los datos requeridos
    And selecciona pagar y confirmar orden
    Then la pagina confirma orden generada exitosamente
    Then hacer logout buy

