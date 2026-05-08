package com.myselenium.testCases;

import com.myselenium.actionDriver.ActionDriver;
import com.myselenium.base.BaseClass;
import com.myselenium.pageObjects.HomePage;
import com.myselenium.pageObjects.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePageTest extends BaseClass{

    private HomePage homePage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setupHomePageTest(){
        loginPage = new LoginPage(getDriver());
        homePage = new HomePage(getDriver());
        System.out.println("Home page Test setup complete ✅✅");
    }

    @Test
    public void verifyHrmLogo(){
        loginPage.login(getProp().getProperty("validUsername"), getProp().getProperty("validPassword"));
        Assert.assertTrue(homePage.verifyOrangeHRMLogo(), "Logo is not present after login");
    }

}
