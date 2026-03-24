package com.automationexercise.demo.stepdefinitions;

import com.automationexercise.demo.utility.BrowserDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import static com.automationexercise.demo.pageobjects.PagObjeHome.*;

public class StepPagHome {

    WebDriver driver = BrowserDriver.getDriver();

    @Given("Un usuario ingresa a la pagina principal de automationexercise.com")
    public void un_usuario_ingresa_a_la_pagina_principal_de_automationexercise_com() throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.automationexercise.com/");
        Thread.sleep(2000);
        validarPaginaPrincipal();
    }

    @When("selecciona la opcion de SignupLogin")
    public void selecciona_la_opcion_de_signup_login() {
        clicBotonSignupLogin();
    }

    @When("selecciona visaulizar producto")
    public void selecciona_visaulizar_producto() {
        clicBotonVerProducto();
    }

    @When("selecciono eliminar cuenta")
    public void selecciono_eliminar_cuenta() {
        clicBotonDeleteAccount();
    }

    @Then("se visualiza confirmacion de la eliminacion de la cuenta")
    public void se_visualiza_confirmacion_de_la_eliminacion_de_la_cuenta() {
        validarCuentaEliminadaHome();
    }

}
