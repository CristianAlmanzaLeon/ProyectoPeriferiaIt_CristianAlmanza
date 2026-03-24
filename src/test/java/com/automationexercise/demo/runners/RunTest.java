package com.automationexercise.demo.runners;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.runner.RunWith;


import static com.automationexercise.demo.utility.BrowserDriver.driver;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/com.nopcommerce.demo.features",
        glue = "com.automationexercise.demo.stepdefinitions",
        //tags = "@DeleteTestEsce1",
        plugin = {"pretty", "html:target/cucumber-report.html"}
)

public class RunTest {

    public RunTest(){

    }

    @AfterClass
    public static void fd(){
        System.out.println("Cerrando el webDriver...");
        driver.quit();
    }
}
