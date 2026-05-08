package com.myselenium.pageObjects;

import com.myselenium.actionDriver.ActionDriver;
import com.myselenium.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPage {

    private ActionDriver actionDriver;

    // Dependency injection
//    public LoginPage(ActionDriver actionDriver) {
//        this.actionDriver = actionDriver;
//    }

    public LoginPage(WebDriver driver) {
        this.actionDriver = BaseClass.getActionDriver();
    }

    //Define locators using By class

    private By usernameField = By.name("username");
    private By passwordField = By.cssSelector("input[placeholder='Password']");
    private By loginButton = By.xpath("//button[@type='submit']");
    private By errorMessage = By.xpath("//p[text()='Invalid credentials']");

    //Method to perform login
    public void login(String username, String password) {
        actionDriver.enterText(usernameField, username);
        actionDriver.enterText(passwordField, password);
        actionDriver.click(loginButton);
    }

    //Method to check if error message is displayed
    public boolean isErrorMessageDisplayed(){
        actionDriver.isDisplayed(errorMessage);
        return false;
    }

    //Method to get the text from error message
    public String getErrorMessageText(){
        return actionDriver.getText(errorMessage);
    }

    //Verify error message is correct
    public boolean verifyErrorMessage(String expectedErrorMessage){
        return actionDriver.compareText(errorMessage, expectedErrorMessage);
    }

}
