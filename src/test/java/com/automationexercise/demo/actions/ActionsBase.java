package com.automationexercise.demo.actions;

import com.automationexercise.demo.utility.BrowserDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ActionsBase extends BrowserDriver {

    static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    public static void hacerClicBoton(String xpathBoton){
        driver.findElement(By.xpath(xpathBoton)).click();
    }

    public static void escribirTexto(String xpathCampo, String texto){
        driver.findElement(By.xpath(xpathCampo)).sendKeys(texto);
    }

    public static void hacerClick(String xpathBoton){
        driver.findElement(By.xpath(xpathBoton)).click();
    }

    public static void seleccionarElementoVisibleLista(String xpathCampo, String texto){
        Select lista = new Select(driver.findElement(By.xpath(xpathCampo)));
        lista.selectByVisibleText(texto);
    }

    public static void scrollVerElemento(String xpathElemento){
        WebElement element = driver.findElement(By.xpath(xpathElemento));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
}
