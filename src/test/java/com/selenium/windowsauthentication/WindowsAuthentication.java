package com.selenium.windowsauthentication;

import com.selenium.base.BaseTest;
import com.selenium.listeners.TestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class,com.selenium.listeners.CustomReporter.class})
public class WindowsAuthentication extends BaseTest {

    @Test(priority = 1, groups = "RegressionTest")
    public void openEncodedHerokuopApplicaiton(){
        windowsAuthentication.openWindowsAuthenticationPage();
    }
}
