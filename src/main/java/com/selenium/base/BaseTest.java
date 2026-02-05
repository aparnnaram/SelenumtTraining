package com.selenium.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class BaseTest {

    private WebDriver driver;


    public void createDriver(String browser){
        switch(browser){
            case "chrome":
                driver = new ChromeDriver();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
                driver.manage().window().maximize();
                break;
            case "edge":
                driver = new EdgeDriver();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
                driver.manage().window().maximize();
                break;
            case  "firefox":
                driver = new FirefoxDriver();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
                driver.manage().window().maximize();
                break;
        }
        System.out.println("Driver is created for " + browser);
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void launchApplication(){
        driver.get("https://acme-test.uipath.com/login");
        System.out.println("Acme test site is opened");
    }
    public void closeAcmeTest(){
        driver.quit();
        System.out.println("Acme test site is closed");
    }



//    public static void main(String[] args) {
//        BaseTest baseTest = new BaseTest();
//        baseTest.createDriver("chrome");;
//        baseTest.loginAcmeTest();
//        baseTest.closeAcmeTest();
//    }
}
