package com.selenium.pageobjects;

import com.selenium.base.BaseTest;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;


public class DashboardPage extends BaseTest {
    WebDriver driver;
    WebElement logOut;
    WebElement welcome;
    SoftAssert softAssert = new SoftAssert();

    public DashboardPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath="//button[contains(.,'User options')]")
    public WebElement userOptionsButton;

    @FindBy(xpath="//a[normalize-space()='Reset test data']")
    public WebElement resetTestDataButton;

    @FindBy(xpath="//button[@id='buttonRTD']")
    public WebElement resetTestDataElement;

    public void logouutFromApplication(){
//        logOut = driver.findElement(By.linkText("Log Out"));
        logOut = driver.findElement(By.partialLinkText("Out"));
        logOut.click();
    }
    public void validateLoginSuccessful(){
//        welcome = driver.findElement(By.tagName("h1"));
//        List<WebElement> h1Elements = driver.findElements(By.tagName("h1"));
//        WebElement secondH1 = h1Elements.get(1); // index starts from 0

        welcome = driver.findElement(By.xpath("//h1[contains(text(),'Welcome')]"));
        String actualResult = welcome.getText();
        System.out.println(actualResult);
        softAssert.assertTrue(actualResult.contains("Welcome"));
//        String expectedResult = "Welcome, ramanswamy@rediffmail.com to System 1.";
//        softAssert.assertEquals(actualResult,expectedResult);
//        System.out.println("Login is successful");
    }
    public void clickOnUserOptions(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        userOptionsButton.click();
        resetTestDataButton.click();
        resetTestDataElement.click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }
}
