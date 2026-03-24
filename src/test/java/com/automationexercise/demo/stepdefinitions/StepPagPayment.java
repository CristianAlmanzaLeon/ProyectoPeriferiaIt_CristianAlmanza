package com.automationexercise.demo.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.automationexercise.demo.pageobjects.PagObjePayment.*;

public class StepPagPayment {

    @Then("se visualiza el carrito de compras")
    public void se_visualiza_el_carrito_de_compras() {
        validarPaginaPayments();
    }

    @When("procede a seleccionar la opcion de Checkout")
    public void procede_a_seleccionar_la_opcion_de_checkout() {
        clicBotonProcederCheckOutPayments();
    }

    @Then("se visualizan los detalles de la compra")
    public void se_visualizan_los_detalles_de_la_compra() {
        validarDetallesCompraPayments();
    }

    @When("selecciona generar orden")
    public void selecciona_generar_orden() {
        clicBotonGenerarOrdenPayments();
    }

    @Then("se evidencia formaulario para el metodo de pago")
    public void se_evidencia_formaulario_para_el_metodo_de_pago() {
        validarFormularioTarjetaPayments();
    }

    @When("ingresan los datos requeridos")
    public void ingresan_los_datos_requeridos() {
        ingresarDatosTarjetaPayment();
    }

    @When("selecciona pagar y confirmar orden")
    public void selecciona_pagar_y_confirmar_orden() {
        clicBotonPagarConfirmarOrdenPayments();
    }

    @Then("la pagina confirma orden generada exitosamente")
    public void la_pagina_confirma_orden_generada_exitosamente() {
        validarCreacionOrdenPayments();
    }

    @Then("hacer logout buy")
    public void hacer_logout_buy() {
        clicBotonLogoutPayments();
    }


}
