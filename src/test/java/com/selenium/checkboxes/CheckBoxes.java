package com.selenium.checkboxes;

import com.selenium.base.BaseTest;
import com.selenium.listeners.TestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class,com.selenium.listeners.CustomReporter.class})
public class CheckBoxes extends BaseTest {

    @Test(priority = 1, groups = "SmokeTest")
    public void openApplicationForCheckBox(){
        checkboxPage.openApplicationForCheckboxes();
    }
    @Test(priority = 2, groups = "SmokeTest")
    public void selectCheckboxOption(){
        checkboxPage.clickCheckboxByLabel("Home");
    }
}
