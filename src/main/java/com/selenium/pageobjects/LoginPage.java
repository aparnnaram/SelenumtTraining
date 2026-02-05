package com.selenium.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.selenium.base.BaseTest;



public class LoginPage {
    WebDriver driver;
    WebElement email;
    WebElement password;
    WebElement login;
    BaseTest baseTest=new BaseTest();

    public void enterEmail(WebDriver driver, String emailAddress){
        email=driver.findElement(By.id("email"));
        email.sendKeys(emailAddress);
        System.out.println("Email entered successfully");
    }
    public void enterPassword(WebDriver driver, String pwd){
        password=driver.findElement(By.name("password"));
        password.sendKeys(pwd);
        System.out.println("Password entered successfully");
    }
    public void clickOnLoginButton(WebDriver driver){
        login=driver.findElement(By.xpath("//button[@type='submit']"));
//        login = driver.findElement(By.tagName("button"));
        login.click();
        System.out.println("Login button clicked successfully");
    }
}
