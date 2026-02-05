package com.selenium.login;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import com.selenium.pageobjects.LoginPage;
import com.selenium.base.BaseTest;
import com.selenium.pageobjects.DashboardPage;

public class LoginTest {
    WebDriver driver;
    LoginPage loginPage = new LoginPage();
    BaseTest baseTest = new BaseTest();
    DashboardPage dashboardPage = new DashboardPage();

    @Test(priority=1)
    public void loginToAcmeTestApp(){
        System.out.println("Login Test Started");
        baseTest.createDriver("chrome");
        driver = baseTest.getDriver();
        baseTest.launchApplication();
        loginPage.enterEmail(driver,"ramanswamy@rediffmail.com");
        loginPage.enterPassword(driver,"EKY9GJ");
        loginPage.clickOnLoginButton(driver);
        dashboardPage.validateLoginSuccessful(driver);
    }

    @Test(priority = 2)
    public void logOutApplication(){
        dashboardPage.logouutFromApplication(driver);
        System.out.println("Logout Test Completed");
    }
    @Test(priority = 3)
    public void closeAcmeTestApp(){
        System.out.println("Close Test Started");
//        driver.close();
        driver.quit();
    }
}
