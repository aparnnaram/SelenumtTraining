package com.selenium.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ListboxPage {
    WebDriver driver;
    public ListboxPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath="//select[@id='list1']")
    WebElement  listBox;


    public void openApplicationFoListbox(){
        driver.navigate().to("https://testing.qaautomationlabs.com/list-box.php");
    }
    public void selectItemFromLostbox(){
        Select select = new Select(listBox);

    }
}
