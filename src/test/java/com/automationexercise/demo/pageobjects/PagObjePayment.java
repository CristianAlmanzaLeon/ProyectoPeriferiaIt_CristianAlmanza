package com.automationexercise.demo.pageobjects;

import static com.automationexercise.demo.actions.ActionAssert.validarElemento;
import static com.automationexercise.demo.actions.ActionWait.esperarElemento;
import static com.automationexercise.demo.actions.ActionsBase.escribirTexto;
import static com.automationexercise.demo.actions.ActionsBase.hacerClicBoton;

public class PagObjePayment {

    public static String botonProcederCheckout_Xpath = "//a[@class='btn btn-default check_out']";
    public static String textoDetallesCompra_Xpath = "//h2[normalize-space()='Review Your Order']";
    public static String botonGenerarOrden_Xpath = "//a[@class='btn btn-default check_out']";
    public static String textoFormularioCompra_Xpath = "(//h2[normalize-space()='Payment'])[1]";
    public static String campoNombreTarjeta_Xpath = "//input[@data-qa='name-on-card']";
    public static String campoNumeroTarjeta_Xpath = "//input[@data-qa='card-number']";
    public static String campoCvcTarjeta_Xpath = "//input[@data-qa='cvc']";
    public static String campoExpiraMesTarjeta_Xpath = "//input[@data-qa='expiry-month']";
    public static String campoExpiraAno_Xpath = "//input[@data-qa='expiry-year']";
    public static String botonPagarConfirmarOrden_Xpath = "//button[@data-qa='pay-button']";
    public static String textoOrdenCreada_Xpath = "//b[normalize-space()='Order Placed!']";
    public static String botonLoguot_Xpath = "//a[normalize-space()='Logout']";

    public static void validarPaginaPayments(){
        esperarElemento(botonProcederCheckout_Xpath);
        validarElemento(botonProcederCheckout_Xpath);
    }

    public static void validarDetallesCompraPayments(){
        esperarElemento(textoDetallesCompra_Xpath);
        validarElemento(textoDetallesCompra_Xpath);
    }

    public static void validarFormularioTarjetaPayments(){
        esperarElemento(textoFormularioCompra_Xpath);
        validarElemento(textoFormularioCompra_Xpath);
    }

    public static void validarCreacionOrdenPayments(){
        esperarElemento(textoOrdenCreada_Xpath);
        validarElemento(textoOrdenCreada_Xpath);
    }

    public static void clicBotonProcederCheckOutPayments(){
        hacerClicBoton(botonProcederCheckout_Xpath);
    }

    public static void clicBotonPagarConfirmarOrdenPayments(){
        hacerClicBoton(botonPagarConfirmarOrden_Xpath);
    }

    public static void clicBotonGenerarOrdenPayments(){
        hacerClicBoton(botonGenerarOrden_Xpath);
    }

    public static void clicBotonLogoutPayments(){
        hacerClicBoton(botonLoguot_Xpath);
    }

    public static void ingresarDatosTarjetaPayment(){
        escribirTexto(campoNombreTarjeta_Xpath, "Cristian Tarjeta Principal");
        escribirTexto(campoNumeroTarjeta_Xpath, "5874 5478 6321 5450");
        escribirTexto(campoCvcTarjeta_Xpath, "524");
        escribirTexto(campoExpiraMesTarjeta_Xpath, "22");
        escribirTexto(campoExpiraAno_Xpath, "2028");
    }


}
