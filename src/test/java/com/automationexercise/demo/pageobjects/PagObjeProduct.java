package com.automationexercise.demo.pageobjects;

import static com.automationexercise.demo.actions.ActionAssert.validarElemento;
import static com.automationexercise.demo.actions.ActionWait.esperarElemento;
import static com.automationexercise.demo.actions.ActionsBase.escribirTexto;
import static com.automationexercise.demo.actions.ActionsBase.hacerClicBoton;

public class PagObjeProduct {

    public static String textoProducto_Xpath = "//h2[normalize-space()='Blue Top']";
    public static String campoCantidadProducto_Xpath = "//input[@id='quantity']";
    public static String botonAgregarCarrito_Xpath = "//button[@type='button']";
    public static String textoProductoAgregado_Xpath = "(//h4[normalize-space()='Added!'])[1]";
    public static String botonVerCarta_Xpath = "//u[normalize-space()='View Cart']";

    public static void validarPaginaProducto(){
        esperarElemento(textoProducto_Xpath);
        validarElemento(textoProducto_Xpath);
    }

    public static void ingresarCantidadProducto(){
        escribirTexto(campoCantidadProducto_Xpath, "2");
    }

    public static void clicBotonAgregarCarrito(){
        hacerClicBoton(botonAgregarCarrito_Xpath);
    }

    public static void confirmarProductoagregado(){
        esperarElemento(textoProductoAgregado_Xpath);
        validarElemento(textoProductoAgregado_Xpath);
    }

    public static void clicBotonVerCarta(){
        hacerClicBoton(botonVerCarta_Xpath);
    }

}
