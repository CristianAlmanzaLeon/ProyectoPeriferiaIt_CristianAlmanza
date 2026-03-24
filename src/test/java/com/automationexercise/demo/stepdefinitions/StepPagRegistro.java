package com.automationexercise.demo.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.automationexercise.demo.pageobjects.PagObjeRegistro.*;

public class StepPagRegistro {

    @Then("carga pagina de formulario de Registro")
    public void carga_pagina_de_formulario_de_registro() {
        validarPaginaRegistro();
    }

    @When("selecciona el genero {string} en pagina de Registro")
    public void selecciona_el_genero_en_pagina_de_registro(String string) {
        seleccionarGeneroRegistro(string);
    }

    @When("ingresa campo de contrasena {string} en pagina de Registro")
    public void ingresa_campo_de_contrasena_en_pagina_de_registro(String string) {
        ingresarContrasenaRegistro(string);
    }

    @When("selecciona fecha de nacimiento en pagina de Registro")
    public void selecciona_fecha_de_nacimiento_en_pagina_de_registro() {
        ingresarFechaNacimiento();
    }

    @When("ingresa campo de nombre {string} en pagina de Registro")
    public void ingresa_campo_de_nombre_en_pagina_de_registro(String string) {
        ingresarNombreRegistro(string);
    }

    @When("ingresa campo de apellido {string} en pagina de Registro")
    public void ingresa_campo_de_apellido_en_pagina_de_registro(String string) {
        ingresarApellidoRegistro(string);
    }

    @When("ingresa campo de direccion {string} en pagina de Registro")
    public void ingresa_campo_de_direccion_en_pagina_de_registro(String string) {
        ingresarDireccionRegistro(string);
    }

    @When("selecciona pais {string} en pagina de Registro")
    public void selecciona_pais_en_pagina_de_registro(String string) {
        seleccionarPaisRegistro(string);
    }

    @When("ingresa estado {string} en pagina de Registro")
    public void ingresa_estado_en_pagina_de_registro(String string) {
        ingresarEstadoRegistro(string);
    }

    @When("ingresa ciudad {string} en pagina de Registro")
    public void ingresa_ciudad_en_pagina_de_registro(String string) {
        ingresarCiudadRegistro(string);
    }

    @When("ingresa zipcode {string} en pagina de Registro")
    public void ingresa_zipcode_en_pagina_de_registro(String string) {
        ingresarZipcodeRegistro(string);
    }

    @When("ingresa numero celular {string} en pagina de Registro")
    public void ingresa_numero_celular_en_pagina_de_registro(String string) {
        ingresarNumeroTelefonicoRegistro(string);
    }

    @When("hace clic en el boton de Create Account")
    public void hace_clic_en_el_boton_de_create_account() {
        clickBotonCreateAccount();
    }

    @Then("se crea registro del nuevo ususario")
    public void se_crea_registro_del_nuevo_ususario() {
        validarCreacionUsuarioExitosoRegistro();
        clicBotonContinue();
    }

    @Then("hacer logout registro")
    public void hacer_logout_registro() {
        clicBotonLogOut();
    }

    @Then("no se crea registro del nuevo ususario")
    public void no_se_crea_registro_del_nuevo_ususario() {
        validarPaginaRegistro();
    }

}
