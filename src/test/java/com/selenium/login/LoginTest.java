package com.selenium.login;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import com.selenium.pageobjects.LoginPage;
import com.selenium.base.BaseTest;
import com.selenium.pageobjects.DashboardPage;

public class LoginTest extends BaseTest {
//    WebDriver driver;
//    LoginPage loginPage = new LoginPage();
//    BaseTest baseTest = new BaseTest();
//    DashboardPage dashboardPage = new DashboardPage();

//    public LoginTest(){
//        this.driver=getDriver();
//    }

    @Test(priority=1)
    public void loginToAcmeTestApp(){
        System.out.println("Login Test Started");

//        createDriver("chrome");
//        launchApplication();
//        driver = getDriver();
        loginPage.enterEmail("ramanswamy@rediffmail.com");
        loginPage.enterPassword("EKY9GJ");
//        loginPage.enterFormField(driver,"Email:","input","ramanswamy@rediffmail.com");
//        loginPage.enterFormField(driver,"Password:","input","EKY9GJ");
        loginPage.clickOnLoginButton();
//        loginPage.enterEmailCSSUsingId(driver,"ramanswamy@rediffmail.com");
//        loginPage.enterPasswordCSSUsingId(driver,"EKY9GJ");
//        loginPage.clickOnLoginCSSUsingClass(driver);
//        loginPage.enterEmailCSSUsingTag(driver,"ramanswamy@rediffmail.com");
//        loginPage.enterPasswordCSSUsingTag(driver,"EKY9GJ");
//        loginPage.enterEmailCSSUsingTagExactMatch(driver,"ramanswamy@rediffmail.com");
//        loginPage.enterPasswordCSSUsingTagExactMatch(driver,"EKY9GJ");
//        loginPage.enterEmailCSSUsingTagPartialMatch(driver,"ramanswamy@rediffmail.com");
//        loginPage.enterPasswordCSSUsingTagPartialMatch(driver,"EKY9GJ");
//        loginPage.clickOnLoginCSSUsingTag(driver);
//        dashboardPage.validateLoginSuccessful(driver);
//        loginPage.enterEmailCSSUsingTagPartialMatch(driver,"ramanswamy@rediffmail.com");
//        loginPage.enterEmail(driver,"ramanswamy@rediffmail.com");
//        loginPage.enterPassword(driver,"EKY9GJ");
//        loginPage.enterPasswordCSSUsingTagPartialMatch("EKY9GJ");
//        loginPage.clickOnLoginButton(driver);
        dashboardPage.validateLoginSuccessful();
    }

//    @Test(priority = 2)
//    public void logOutApplication(){
//        dashboardPage.logouutFromApplication();
//        System.out.println("Logout Test Completed");
//    }
//    @Test(priority = 3)
//    public void closeAcmeTestApp(){
//        System.out.println("Close Test Started");
////        driver.close();
//        getDriver().quit();
//    }
}
