package com.automationexercise.demo.pageobjects;

import com.automationexercise.demo.utility.BrowserDriver;

import static com.automationexercise.demo.actions.ActionAssert.*;
import static com.automationexercise.demo.actions.ActionWait.*;
import static com.automationexercise.demo.actions.ActionsBase.*;

public class PagObjeSignupLogin extends BrowserDriver {

    public static String textoPagina_Xpath = "//h2[normalize-space()='New User Signup!']";
    public static String campoNombre_Xpath = "//input[@data-qa='signup-name']";
    public static String campoCorreoNew_Xpath = "//input[@data-qa='signup-email']";
    public static String botonSignup_Xpath = "//button[@data-qa='signup-button']";
    public static String campoCorreoLogin_Xpath = "//input[@data-qa='login-email']";
    public static String campoContrasena_Xpath = "//input[@data-qa='login-password']";
    public static String botonLogin_Xpath = "//button[@data-qa='login-button']";
    public static String botonLogout_Xpath = "//a[normalize-space()='Logout']";
    public static String textoLoginFallido_Xpath = "//p[normalize-space()='Your email or password is incorrect!']";
    public static String textoLoginExitoso_Xpath = "//b[normalize-space()='Cristian Test3']";

    public static void validarPaginaSignupLogin(){
        esperarElemento(textoPagina_Xpath);
        validarElemento(textoPagina_Xpath);
    }

    public static void ingresarNombre(String texto){
        escribirTexto(campoNombre_Xpath, texto);
    }

    public static void ingresarCorreoNuevo(String texto){
        escribirTexto(campoCorreoNew_Xpath, texto);
    }

    public static void clickBotonSignup(){
        hacerClick(botonSignup_Xpath);
    }

    public static void ingresarCorreoLogin(String texto){
        escribirTexto(campoCorreoLogin_Xpath, texto);
    }

    public static void ingresarContrasena(String texto){
        escribirTexto(campoContrasena_Xpath, texto);
    }

    public static void clickBotonLogin(){
        hacerClick(botonLogin_Xpath);
    }

    public static void clickBotonLogout(){
        hacerClick(botonLogout_Xpath);
    }

    public static void validarLoginFallido(){
        esperarElemento(textoLoginFallido_Xpath);
        validarElemento(textoLoginFallido_Xpath);
    }

    public static void validarLoginExitoso(){
        esperarElemento(textoLoginExitoso_Xpath);
        validarElemento(textoLoginExitoso_Xpath);
    }
}
