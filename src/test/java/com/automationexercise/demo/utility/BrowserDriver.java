package com.automationexercise.demo.utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

import java.io.File;

public class BrowserDriver {

    public static WebDriver driver;

    public static WebDriver getDriver(){
        if(driver == null){

//            ChromeOptions options = new ChromeOptions();
//            options.addExtensions(new File("./extensions/AdBlock.crx"));
//
//            System.setProperty("webdriver.chrome.driver", "src/test/resources/webDrivers/chromedriver.exe");
//            driver = new ChromeDriver();

            FirefoxProfile profile = new FirefoxProfile();
            profile.addExtension(new File("extensions/adblock_plus-4.35.0.xpi"));
            FirefoxOptions options = new FirefoxOptions();
            options.setProfile(profile);
            driver = new FirefoxDriver(options);

        }
        return driver;
    }

    public void close(){
        this.driver.close();

    }

}
