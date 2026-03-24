package com.automationexercise.demo.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.automationexercise.demo.pageobjects.PagObjeSignupLogin.*;

public class StepPagSignupLogin {

    @Then("carga la pagina de SignupLogin")
    public void carga_la_pagina_de_signup_login() {
        validarPaginaSignupLogin();
    }

    @When("ingresa campo de nombre {string} en pagina de SignupLogin")
    public void ingresa_campo_de_nombre_en_pagina_de_signup_login(String string) {
        ingresarNombre(string);
    }

    @When("ingresa campo de correo nuevo {string} en pagina de SignupLogin")
    public void ingresa_campo_de_correo_nuevo_en_pagina_de_signup_login(String string) {
        ingresarCorreoNuevo(string);
    }

    @When("hace clic en el boton de Signup")
    public void hace_clic_en_el_boton_de_signup() {
        clickBotonSignup();
    }

    @When("ingresa campo de correo login {string} en pagina de SignupLogin")
    public void ingresa_campo_de_correo_login_en_pagina_de_signup_login(String string) {
        ingresarCorreoLogin(string);
    }

    @When("ingresa campo de contrasena {string} en pagina de SignupLogin")
    public void ingresa_campo_de_contrasena_en_pagina_de_signup_login(String string) {
        ingresarContrasena(string);
    }

    @When("hace clic en el boton de Login")
    public void hace_clic_en_el_boton_de_Login() {
        clickBotonLogin();
    }

    @Then("no logra ingresar a la cuenta usuario por dato incorrecto")
    public void no_logra_ingresar_a_la_cuenta_usuario_por_dato_incorrecto() {
        validarLoginFallido();
    }

    @Then("logra ingresar a la cuenta usuario")
    public void logra_ingresar_a_la_cuenta_usuario() {
        validarLoginExitoso();
    }

    @Then("hacer logout login")
    public void hacer_logout_login() {
        clickBotonLogout();
    }

}
