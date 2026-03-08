package com.selenium.useroptions;
import com.selenium.pageobjects.DashboardPage;
import com.selenium.pageobjects.LoginPage;
import org.openqa.selenium.WebDriver;
import com.selenium.base.BaseTest;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

public class ResetTestDataTest extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(ResetTestDataTest.class);

    @Test(priority = 1)
    public void resetTheTestData(){
//        launchApplication();
        loginPage.enterEmail("ramanswamy@rediffmail.com");
        loginPage.enterPassword("EKY9GJ");
        loginPage.clickOnLoginButton();
        dashboardPage.clickOnUserOptions();
    }
}