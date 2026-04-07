package com.selenium.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v141.page.Page;
import org.openqa.selenium.support.PageFactory;

public class CheckboxPage {
    WebDriver driver;

    public CheckboxPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    public void openApplicationForCheckboxes() {
        driver.navigate().to("https://demoqa.com/checkbox");
    }

    public void clickCheckboxByLabel(String label) {

        String xpath = "//span[normalize-space(text())='" + label + "']" +
                "/ancestor::span[contains(@class,'rc-tree-node-content-wrapper')]" +
                "/preceding-sibling::span[contains(@class,'rc-tree-checkbox')]";

        WebElement checkbox = driver.findElement(By.xpath(xpath));

        checkbox.click();

        System.out.println("Clicked checkbox for label: " + label);
    }

}
