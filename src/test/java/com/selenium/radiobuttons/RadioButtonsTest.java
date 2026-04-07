package com.selenium.radiobuttons;


import com.selenium.base.BaseTest;
import com.selenium.listeners.TestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class,com.selenium.listeners.CustomReporter.class})
public class RadioButtonsTest extends BaseTest {

    @Test(priority=1, groups = "RegressionTest")
    public void selectRadioButton(){
        radioButtonsPage.openApplicationForRadioButtons();
        radioButtonsPage.selectRadioButton();
    }
}
