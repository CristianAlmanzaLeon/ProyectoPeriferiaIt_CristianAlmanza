package com.automationexercise.demo.actions;

import org.junit.Assert;
import org.openqa.selenium.By;

import static com.automationexercise.demo.utility.BrowserDriver.driver;

public class ActionAssert {

    public static void validarElemento(String xpathElemento){
        Assert.assertTrue(driver.findElement(By.xpath(xpathElemento)).isDisplayed());
    }
}
