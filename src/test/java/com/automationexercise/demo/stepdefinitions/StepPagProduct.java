package com.automationexercise.demo.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.automationexercise.demo.pageobjects.PagObjeProduct.*;

public class StepPagProduct {

    @Then("carga la pagina de detalles del producto")
    public void carga_la_pagina_de_detalles_del_producto() {
        validarPaginaProducto();
    }

    @When("ingresa la cantidad")
    public void ingresa_la_cantidad() {
        ingresarCantidadProducto();
    }

    @When("selecciona la opcion de agregar al carrito de compras")
    public void selecciona_la_opcion_de_agregar_al_carrito_de_compras() {
        clicBotonAgregarCarrito();
    }

    @Then("se confirma que el producto fue agregado al carrito de compras")
    public void se_confirma_que_el_producto_fue_agregado_al_carrito_de_compras() {
        confirmarProductoagregado();
    }

    @When("selecciona la opcion ver carta")
    public void selecciona_la_opcion_ver_carta() {
        clicBotonVerCarta();
    }
}
