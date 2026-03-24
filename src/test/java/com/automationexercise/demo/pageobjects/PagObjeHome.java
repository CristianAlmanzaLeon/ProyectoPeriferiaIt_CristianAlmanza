package com.automationexercise.demo.pageobjects;

import com.automationexercise.demo.utility.BrowserDriver;

import static com.automationexercise.demo.actions.ActionAssert.*;
import static com.automationexercise.demo.actions.ActionWait.*;
import static com.automationexercise.demo.actions.ActionsBase.*;

public class PagObjeHome extends BrowserDriver {

    public static String textoHome_Xpath = "(//h2[normalize-space()='Category'])[1]";
    public static String botonSigupLogig_Xpath = "//a[normalize-space()='Signup / Login']";
    public static String botonDeleteAccount_Xpath = "//a[normalize-space()='Delete Account']";
    public static String botonVerProducto_Xpath = "(//a[contains(text(),'View Product')])[1]";
    public static String botonVerProducto4_Xpath = "(//a[contains(text(),'View Product')])[4]";
    public static String textoCuentaEliminada_Xpath = "//b[normalize-space()='Account Deleted!']";

    public static void validarPaginaPrincipal(){
        esperarElemento(textoHome_Xpath);
        validarElemento(textoHome_Xpath);
    }

    public static void validarCuentaEliminadaHome(){
        esperarElemento(textoCuentaEliminada_Xpath);
        validarElemento(textoCuentaEliminada_Xpath);
    }

    public static void clicBotonSignupLogin(){
        hacerClicBoton(botonSigupLogig_Xpath);
    }

    public static void clicBotonVerProducto(){
        scrollVerElemento(botonVerProducto4_Xpath);
        hacerClicBoton(botonVerProducto_Xpath);
    }

    public static void clicBotonDeleteAccount(){
        hacerClicBoton(botonDeleteAccount_Xpath);
    }

}
