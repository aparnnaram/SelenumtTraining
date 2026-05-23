package com.selenium.pageobjects;

import com.selenium.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.List;

public class DropdownListPage extends BaseTest {
    WebDriver driver;
    public String parentWindowHandle;
    public String parentWindowHandleOne;
    public DropdownListPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(id="dropdown")
    public WebElement drompDownElement;

    public void selectDropdownvalue(WebDriver driver){
        WebElement dropdown = driver.findElement(By.id("dropdown"));
        Select select = new Select(dropdown);
        select.selectByVisibleText("Option 3");
        System.out.println("The dropdown value is selected");
    }
    public void openherokuappAndSelectDropdownValue(){

//        driver = getDriver();
        parentWindowHandle = driver.getWindowHandle();
        driver.navigate().to("https://the-internet.herokuapp.com/dropdown");
        List<String> allWindowHandles = driver.getWindowHandles().stream().toList();
        System.out.println(allWindowHandles);
        for (String handle : allWindowHandles) {
            if (!handle.equals(parentWindowHandle)) {
                parentWindowHandleOne = driver.getWindowHandle();
                driver.switchTo().window(handle);
                break;
            }
        }
        Select select = new Select(drompDownElement);
        select.selectByVisibleText("Option 2");
        System.out.println("The dropdown value is selected");
        String actualDropdownSelected = select.getFirstSelectedOption().getText();
        Assert.assertEquals(actualDropdownSelected,"Option 2","The dropdown value is not selected as expected");
        driver.switchTo().window(parentWindowHandle);
    }
}
