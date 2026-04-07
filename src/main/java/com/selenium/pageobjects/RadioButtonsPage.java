package com.selenium.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RadioButtonsPage {
    WebDriver driver;

    @FindBy(xpath="//label[text()='Radio button 1']")
    public WebElement option1RadioButton;

    @FindBy(xpath="//label[text()='Radio button 2']")
    public WebElement option2RadioButton;

    @FindBy(xpath="//label[text()='Radio button 3']")
    public WebElement option3RadioButton;


    public RadioButtonsPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    public void openApplicationForRadioButtons(){
        driver.navigate().to("https://qa-automation-practice.netlify.app/radiobuttons.html");
    }
    public void selectRadioButton(){
        option2RadioButton.click();
        System.out.println("Successfully clicked on 'Option 2' radio button");
    }
}
