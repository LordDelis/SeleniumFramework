package com.myselenium.pageObjects;


import com.myselenium.actionDriver.ActionDriver;
import com.myselenium.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private ActionDriver actionDriver;

//    public HomePage(ActionDriver actionDriver) {
//        this.actionDriver = actionDriver;
//    }

    public HomePage(WebDriver driver) {
        this.actionDriver = BaseClass.getActionDriver();
    }

    //Define locators using By class
    private By adminTab = By.xpath("//span[text()='Admin']");
    private By userNameButton = By.xpath("//p[@class='oxd-userdropdown-name']");
    private By logoutButton = By.xpath("//a[text()='Logout']");
    private By orangeHRMLogo = By.xpath("//img[@alt='client brand banner']");

    //Method to verify if admin tab is visible
    public boolean isAdminTabVisible() {
        return actionDriver.isDisplayed(adminTab);
    }

    //Method to verify orangeHRMLogo
    public boolean verifyOrangeHRMLogo() {
        return actionDriver.isDisplayed(orangeHRMLogo);
    }

    //Method to perform logout action
    public void logout () {
        actionDriver.click(userNameButton);
        actionDriver.click(logoutButton);
    }

}
