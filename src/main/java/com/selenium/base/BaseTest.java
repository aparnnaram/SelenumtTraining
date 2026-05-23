package com.selenium.base;

import com.selenium.pageobjects.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class BaseTest {

    public static WebDriver driver;
    public static LoginPage loginPage;
    public static DashboardPage dashboardPage;
    public String parentWindowHandle;
    public String parentWindowHandleOne;
    public String parentWindowHandleTwo;
    public ActionsPage actionsPage;
    public CheckboxPage checkboxPage;

    public static void createDriver(String browser){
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
public static void closeAcmeTest(){
    driver.quit();
    System.out.println("Acme test site is closed");
}
}
//package com.selenium.base;
//
//import com.selenium.pageobjects.*;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.annotations.BeforeClass;
//import org.testng.asserts.SoftAssert;
//
//
//import java.time.Duration;
//
//public class BaseTest {
//
//    private WebDriver driver;
//    public LoginPage loginPage;
//    public DashboardPage dashboardPage;
//    public DropdownListPage dropdownListPage;
//    public GooglePage googlePage;
//    public WindowsAuthentication windowsAuthentication;
//    public String parentWindowHandle;
//    public String parentWindowHandleOne;
//    public String parentWindowHandleTwo;
//    public RadioButtonsPage radioButtonsPage;
//    public CheckboxPage checkboxPage;
//    public ActionsPage actionsPage;
//
//    public void createDriver(String browser){
//        switch(browser){
//            case "chrome":
//                driver = new ChromeDriver();
//                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
//                driver.manage().window().maximize();
//                break;
//            case "edge":
//                driver = new EdgeDriver();
//                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
//                driver.manage().window().maximize();
//                break;
//            case  "firefox":
//                driver = new FirefoxDriver();
//                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
//                driver.manage().window().maximize();
//                break;
//        }
//        System.out.println("Driver is created for " + browser);
//    }
//
//    public WebDriver getDriver() {
//        return driver;
//    }
//    public void closeAcmeTest(){
//        driver.quit();
//        System.out.println("Acme test site is closed");
//    }
//    @BeforeClass(alwaysRun = true)
//    public void launchApplication(){
//        createDriver("chrome");
//        getDriver().get("https://acme-test.uipath.com/login");
//        System.out.println("Acme test site is opened");
//        loginPage = new LoginPage(getDriver());
//        dashboardPage = new DashboardPage(getDriver());
//        dropdownListPage = new DropdownListPage(getDriver());
//        googlePage = new GooglePage(getDriver());
//        windowsAuthentication = new WindowsAuthentication(getDriver());
//        radioButtonsPage = new RadioButtonsPage(getDriver());
//        checkboxPage = new CheckboxPage(getDriver());
//        actionsPage = new ActionsPage(getDriver());
//    }
//}
