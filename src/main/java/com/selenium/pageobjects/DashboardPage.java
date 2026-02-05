package com.selenium.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;


public class DashboardPage {
    WebElement logOut;
    WebElement welcome;
    SoftAssert softAssert = new SoftAssert();


    public void logouutFromApplication(WebDriver driver){
//        logOut = driver.findElement(By.linkText("Log Out"));
        logOut = driver.findElement(By.partialLinkText("Out"));
        logOut.click();
    }
    public void validateLoginSuccessful(WebDriver driver){
//        welcome = driver.findElement(By.tagName("h1"));
        List<WebElement> h1Elements = driver.findElements(By.tagName("h1"));
        WebElement secondH1 = h1Elements.get(1); // index starts from 0
        String actualResult = secondH1.getText();
        System.out.println(actualResult);
        String expectedResult = "Welcome, ramanswamy@rediffmail.com to System 1.";
        softAssert.assertEquals(actualResult,expectedResult);
        System.out.println("Login is successful");
    }
    public void clickOnUserOptions(WebDriver driver){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        List<WebElement> userOptions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("btn btn-default btn-lg dropdown-toggle")));
        WebElement userOption = userOptions.get(0);
        userOption.click();
    }
}
