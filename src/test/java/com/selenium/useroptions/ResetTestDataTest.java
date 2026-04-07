package com.selenium.useroptions;
import com.selenium.listeners.TestListener;
import com.selenium.base.BaseTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class,com.selenium.listeners.CustomReporter.class})
public class ResetTestDataTest extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(ResetTestDataTest.class);

    @Test(priority = 1, groups = "RegressionTest")
    public void resetTheTestData(){
//        launchApplication();
        loginPage.enterEmail("ramanswamy@rediffmail.com");
        loginPage.enterPassword("EKY9GJ");
        loginPage.clickOnLoginButton();
        dashboardPage.clickOnUserOptions();
    }
}