package com.selenium.dropdowns;

import com.selenium.base.BaseTest;
import com.selenium.listeners.TestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class,com.selenium.listeners.CustomReporter.class})
public class DropDowns extends BaseTest {
    @Test(priority = 1, groups = "RegressionTest")
    public void selectDropDownValue(){
        dropdownListPage.openherokuappAndSelectDropdownValue();
    }
    @Test(priority = 2, groups = "RegressionTest")
    public void selectDynamicValueFromDropDown() throws InterruptedException {
        googlePage.openGoogleeAndSelectDynamicDropdownValue();
    }
}

