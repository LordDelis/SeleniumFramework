package com.myselenium.testCases;

import com.myselenium.actionDriver.ActionDriver;
import com.myselenium.base.BaseClass;
import com.myselenium.pageObjects.HomePage;
import com.myselenium.pageObjects.LoginPage;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseClass {

    private HomePage homePage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setupLoginPageTest(){
        loginPage = new LoginPage(getDriver());
        homePage = new HomePage(getDriver());
        log.info("Login Test setup complete ✅✅");
    }

    @Test(enabled = false)
    public void validLoginTest(){
        loginPage.login(getProp().getProperty("validUsername"), getProp().getProperty("validPassword"));
        Assert.assertTrue(homePage.isAdminTabVisible(), "Admin Tab should be visible after login");
        homePage.logout();
        staticWait(3);
    }

    @Test
    public void invalidLoginTest(){
        loginPage.login(getProp().getProperty("invalidUsername"), getProp().getProperty("invalidPassword"));
        String expectedErrorMessage = "Invalid credentials";
//        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message not displayed");
        Assert.assertTrue(loginPage.verifyErrorMessage(expectedErrorMessage), "Error message should be: " + expectedErrorMessage);
    }
}
