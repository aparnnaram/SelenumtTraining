package com.selenium.hooks;

import com.selenium.base.BaseTest;
import com.selenium.pageobjects.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import static com.selenium.base.BaseTest.createDriver;
import static java.sql.DriverManager.getDriver;

public class Hooks {
    public LoginPage loginPage;
    public DashboardPage dashboardPage;
    public DropdownListPage dropdownListPage;
    public GooglePage googlePage;
    public WindowsAuthentication windowsAuthentication;
    public RadioButtonsPage radioButtonsPage;
    public CheckboxPage checkboxPage;
    public ActionsPage actionsPage;
    public BaseTest baseTest = new BaseTest();


    public static void setup() {
        createDriver("chrome");
        System.out.println("Browser launched successfully: chrome");
    }

    @After
    public void tearDown() {
        BaseTest.closeAcmeTest();
        System.out.println("Browser closed successfully");
    }
    @Before
    public void launchApplication(){
        baseTest.createDriver("chrome");
        baseTest.getDriver().get("https://acme-test.uipath.com/login");
        System.out.println("Acme test site is opened");
        loginPage = new LoginPage(baseTest.getDriver());
        dashboardPage = new DashboardPage(baseTest.getDriver());
        dropdownListPage = new DropdownListPage(baseTest.getDriver());
        googlePage = new GooglePage(baseTest.getDriver());
        windowsAuthentication = new WindowsAuthentication(baseTest.getDriver());
        radioButtonsPage = new RadioButtonsPage(baseTest.getDriver());
        checkboxPage = new CheckboxPage(baseTest.getDriver());
        actionsPage = new ActionsPage(baseTest.getDriver());
    }

}
//package com.selenium.hooks;
//
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import org.openqa.selenium.WebDriver;
//import com.selenium.base.BaseTest;
//import com.selenium.pageobjects.*;
//
//
//public class Hooks extends BaseTest {
//    public static WebDriver driver;
//    String browserName="chrome";
//    public static LoginPage loginPage;
//    public static DashboardPage dashboardPage;
//
//    @Before
//    public void setUp() {
////        String browserName = System.getProperty("browser", "chrome");
//        createDriver(browserName);
//        // Initialize page objects here
//        loginPage = new LoginPage(getDriver());
//        dashboardPage = new DashboardPage(getDriver());
//        getDriver().get("https://acme-test.uipath.com/login");
//        System.out.println("Browser launched successfully: " + browserName);
//    }
//
//    @After
//    public void tearDown() {
//
//        closeAcmeTest();
//
//        System.out.println("Browser closed successfully");
//    }
//}
