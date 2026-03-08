package com.selenium.pageobjects;

import com.selenium.base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class WindowsAuthentication extends BaseTest {
        WebDriver driver;
        public WindowsAuthentication(WebDriver driver)    {
            this.driver = driver;
            PageFactory.initElements(driver, this);
        }

        public void openWindowsAuthenticationPage(){
            String username = "admin";
            String password = "admin";
            String url = "https://" + username + ":" + password + "@the-internet.herokuapp.com/basic_auth";
            driver.get(url);
        }

}
