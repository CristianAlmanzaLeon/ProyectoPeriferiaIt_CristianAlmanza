package com.automationexercise.demo.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static com.automationexercise.demo.actions.ActionsBase.wait;

public class ActionWait {
    public static void esperarElemento(String xpathElemento){
        WebElement elemento = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpathElemento)));
    }
}
