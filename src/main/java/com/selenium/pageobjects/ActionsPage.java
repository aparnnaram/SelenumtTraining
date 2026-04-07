package com.selenium.pageobjects;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ActionsPage {
    WebDriver driver;
    public ActionsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//div/p[text()='Drag me to my target']")
    public WebElement sourceElement;

    @FindBy(xpath="//div/p[text()='Drop here']")
    public WebElement targetElement;

    @FindBy(xpath="//input[@id='target']")
    public WebElement keyPressInputField;

    public void openApplicationForDragAndDrop(){
        driver.navigate().to("https://jqueryui.com/droppable/");
    }
    public void dragAndDropDemo(){
        driver.switchTo().frame(0);
        Actions actions = new Actions(driver);
        actions.dragAndDrop(sourceElement,targetElement).perform();
        System.out.println("Drag and drop action performed successfully");
    }
    public void openApplicationForKeyboardDemo(){
        driver.navigate().to("https://the-internet.herokuapp.com/key_presses?");
    }
    public void keyboardActionsDemo(){
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL).sendKeys("f").keyUp(Keys.CONTROL).build().perform();
    }
}
