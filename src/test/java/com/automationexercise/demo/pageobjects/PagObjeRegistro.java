package com.automationexercise.demo.pageobjects;

import static com.automationexercise.demo.actions.ActionAssert.*;
import static com.automationexercise.demo.actions.ActionWait.*;
import static com.automationexercise.demo.actions.ActionsBase.*;

public class PagObjeRegistro {

    public static String _Xpath = "";
    public static String textoPagina_Xpath = "//b[normalize-space()='Enter Account Information']";
    public static String radioButonGeneroMr_Xpath = "//input[@id='id_gender1']";
    public static String radioButonGeneroMrs_Xpath = "//input[@id='id_gender2']";
    public static String campoContrasena_Xpath = "//input[@data-qa='password']";
    public static String listaDias_Xpath = "//select[@data-qa='days']";
    public static String listaMeses_Xpath = "//select[@data-qa='months']";
    public static String listaAnos_Xpath = "//select[@data-qa='years']";
    public static String campoNombre_Xpath = "//input[@data-qa='first_name']";
    public static String campoApellido_Xpath = "//input[@data-qa='last_name']";
    public static String campoDireccion_Xpath = "//input[@data-qa='address']";
    public static String listaPais_Xpath = "//select[@data-qa='country']";
    public static String campoEstado_Xpath = "//input[@data-qa='state']";
    public static String campoCiudad_Xpath = "//input[@data-qa='city']";
    public static String campoZipcode_Xpath = "//input[@data-qa='zipcode']";
    public static String campoNumeroTelefono_Xpath = "//input[@data-qa='mobile_number']";
    public static String botonCrearCuenta_Xpath = "//button[@data-qa='create-account']";
    public static String textoCuentaCreada_Xpath = "//b[normalize-space()='Account Created!']";
    public static String botonContinue_Xpath = "//a[@data-qa='continue-button']";
    public static String botonLogOut_Xpath = "//a[normalize-space()='Logout']";


    public static void validarPaginaRegistro(){
        esperarElemento(textoPagina_Xpath);
        validarElemento(textoPagina_Xpath);
    }

    public static void validarCreacionUsuarioExitosoRegistro(){
        esperarElemento(textoCuentaCreada_Xpath);
        validarElemento(textoCuentaCreada_Xpath);
    }

    public static void seleccionarGeneroRegistro(String genero){
        if(genero.equals("Mr")){
            hacerClick(radioButonGeneroMr_Xpath);
        }else {
            hacerClick(radioButonGeneroMrs_Xpath);
        }
    }

    public static void ingresarContrasenaRegistro(String texto){
        escribirTexto(campoContrasena_Xpath, texto);
    }

    public static void ingresarFechaNacimiento(){
        seleccionarElementoVisibleLista(listaDias_Xpath, "23");
        seleccionarElementoVisibleLista(listaMeses_Xpath, "April");
        seleccionarElementoVisibleLista(listaAnos_Xpath, "1997");
    }

    public static void ingresarNombreRegistro(String texto){
        escribirTexto(campoNombre_Xpath, texto);
    }

    public static void ingresarApellidoRegistro(String texto){
        escribirTexto(campoApellido_Xpath, texto);
    }

    public static void ingresarDireccionRegistro(String texto){
        escribirTexto(campoDireccion_Xpath, texto);
    }

    public static void seleccionarPaisRegistro(String texto){
        scrollVerElemento(botonCrearCuenta_Xpath);
        seleccionarElementoVisibleLista(listaPais_Xpath, texto);
    }

    public static void ingresarEstadoRegistro(String texto){
        escribirTexto(campoEstado_Xpath, texto);
    }

    public static void ingresarCiudadRegistro(String texto){
        escribirTexto(campoCiudad_Xpath, texto);
    }

    public static void ingresarZipcodeRegistro(String texto){
        escribirTexto(campoZipcode_Xpath, texto);
    }

    public static void ingresarNumeroTelefonicoRegistro(String texto){
        escribirTexto(campoNumeroTelefono_Xpath, texto);
    }

    public static void clickBotonCreateAccount(){
        hacerClicBoton(botonCrearCuenta_Xpath);
    }

    public static void clicBotonContinue(){
        hacerClick(botonContinue_Xpath);
    }

    public static void clicBotonLogOut(){
        hacerClick(botonLogOut_Xpath);
    }

}
