package com.selenium.dropdowns;

import com.selenium.base.BaseTest;
import org.testng.annotations.Test;


public class DropDowns extends BaseTest {
    @Test(priority = 1)
    public void selectDropDownValue(){
        dropdownListPage.openherokuappAndSelectDropdownValue();
    }
    @Test(priority = 2)
    public void selectDynamicValueFromDropDown() throws InterruptedException {
        googlePage.openGoogleeAndSelectDynamicDropdownValue();
    }
}

