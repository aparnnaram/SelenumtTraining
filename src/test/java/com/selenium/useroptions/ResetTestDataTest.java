package com.selenium.useroptions;
import com.selenium.pageobjects.DashboardPage;
import com.selenium.pageobjects.LoginPage;
import org.openqa.selenium.WebDriver;
import com.selenium.base.BaseTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

public class ResetTestDataTest {
    private static final Logger log = LoggerFactory.getLogger(ResetTestDataTest.class);
    DashboardPage dashboardPage = new DashboardPage();
    BaseTest baseTest = new BaseTest();
    LoginPage loginPage = new LoginPage();
    WebDriver driver;

    public ResetTestDataTest(){
        baseTest.createDriver("chrome");
        driver = baseTest.getDriver();
    }
    @Test(priority = 1)
    public void resetTheTestData(){
        baseTest.launchApplication();
        loginPage.enterEmail(driver,"ramanswamy@rediffmail.com");
        loginPage.enterPassword(driver,"EKY9GJ");
        loginPage.clickOnLoginButton(driver);
        dashboardPage.clickOnUserOptions(driver);
    }
}