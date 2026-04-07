package com.selenium.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.selenium.base.BaseTest;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


public class LoginPage extends BaseTest{
    WebDriver driver;
    public LoginPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    WebElement email;
    WebElement password;
    WebElement login;
//    @FindBy(css = "input[name='email']")
    @FindBy(xpath="//input[@name='email']")
    WebElement emailField;
    @FindBy(xpath="//input[@class='form-control ' and @name='password']")
    WebElement passwordField;
    @FindBy(xpath="//button[@type='submit']")
    WebElement loginButton;
    @FindBy(xpath="//strong[text()='These credentials do not match our records.']")
    WebElement errorMessageElement;


//    BaseTest baseTest=new BaseTest();

    public void enterEmail(String emailAddress){
        email=driver.findElement(By.id("email"));

//        email=driver.findElement(By.xpath("//input[@name='email']"));
        email.clear();
        email.sendKeys(emailAddress);
//        emailField.sendKeys(emailAddress);
//        System.out.println("Email entered successfully");
    }
    public void enterPassword(String pwd){
        password=driver.findElement(By.name("password"));
//        password=driver.findElement(By.xpath("//input[@class='form-control ' and @name='password']"));
        password.clear();
        password.sendKeys(pwd);
//        passwordField.sendKeys(pwd);
//        System.out.println("Password entered successfully");
    }
    public void clickOnLoginButton(){
        login=driver.findElement(By.xpath("//button[@type='submit']"));
//        login = driver.findElement(By.tagName("button"));
        login.click();
        System.out.println("Login button clicked successfully");
    }
    public static void enterFormField(WebDriver driver,
                                      String labelText,
                                      String tagName,
                                      String value) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // 1) Build label XPath
        String labelXpath = String.format("//label[normalize-space()='%s']", labelText);

        // 2) Build tag XPath (relative part)
        String tagXpath = String.format("/following::%s[1]", tagName);

        // 3) Concatenate to make final XPath
        String finalXpath = labelXpath + tagXpath;

        // 4) Find the field and interact
        WebElement field = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(finalXpath))
        );

        field.clear();
        field.sendKeys(value);

        System.out.println("Entered value for: " + labelText);
    }
    public void enterEmailCSSUsingId(WebDriver driver, String emailAddress){
        email=driver.findElement(By.cssSelector("#email"));
        email.clear();
        email.sendKeys(emailAddress);
    }
    public void enterEmailCSSUsingTag(WebDriver driver, String emailAddress){
        email=driver.findElement(By.cssSelector("input[name='email']"));
        email.clear();
        email.sendKeys(emailAddress);
    }
    public void enterEmailCSSUsingTagExactMatch(WebDriver driver, String emailAddress){
        email=driver.findElement(By.cssSelector("input[name='email']"));
        email.clear();
        email.sendKeys(emailAddress);
    }
    public void enterEmailCSSUsingTagPartialMatch(WebDriver driver, String emailAddress){
        email=driver.findElement(By.cssSelector("input[name*='mail']"));
        email.clear();
        email.sendKeys(emailAddress);
    }
    public void enterPasswordCSSUsingId(WebDriver driver, String passwordText){
        password=driver.findElement(By.cssSelector("#password"));
        password.clear();
        password.sendKeys(passwordText);
    }
    public void enterPasswordCSSUsingTag(WebDriver driver, String passwordText){
        password=driver.findElement(By.cssSelector("input[name='password']"));
        password.clear();
        password.sendKeys(passwordText);
    }
    public void enterPasswordCSSUsingTagExactMatch(WebDriver driver, String passwordText){
        password=driver.findElement(By.cssSelector("input[name='password']"));
        password.clear();
        password.sendKeys(passwordText);
    }
    public void enterPasswordCSSUsingTagPartialMatch(WebDriver driver, String passwordText){
        password=driver.findElement(By.cssSelector("input[name*='word']"));
        password.clear();
        password.sendKeys(passwordText);
    }
    public void clickOnLoginCSSUsingClass(WebDriver driver){
        login = driver.findElement(By.cssSelector(".btn.btn-primary"));
        login.click();
    }
    public void clickOnLoginCSSUsingTag(WebDriver driver){
        login = driver.findElement(By.cssSelector("button[type='submit']"));
        login.click();
    }
    public void validateErrorMessage(){
        String actualErrorMessage = errorMessageElement.getText();
        String expectedErrorMessage = "These credentials do not match our records.";
        Assert.assertEquals(actualErrorMessage,expectedErrorMessage,"Error message validation failed");
    }
}
