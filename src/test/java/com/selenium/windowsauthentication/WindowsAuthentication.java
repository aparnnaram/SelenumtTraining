package com.selenium.windowsauthentication;

import com.selenium.base.BaseTest;
import org.testng.annotations.Test;

public class WindowsAuthentication extends BaseTest {

    @Test(priority = 1)
    public void openEncodedHerokuopApplicaiton(){
        windowsAuthentication.openWindowsAuthenticationPage();
    }
}
