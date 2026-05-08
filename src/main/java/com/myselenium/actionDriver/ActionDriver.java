package com.myselenium.actionDriver;

import com.myselenium.base.BaseClass;
import com.myselenium.utility.LoggerManager;
import org.apache.logging.log4j.Logger;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ActionDriver {

    private WebDriver driver;
    private WebDriverWait wait;
    public static final Logger log = BaseClass.log;

    //Constructor
    public ActionDriver(WebDriver driver) {
        this.driver = driver;
        int explicitWait = Integer.parseInt(BaseClass.getProp().getProperty("explicitWait"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        log.info("Web driver instance is created");
    }

    //Wait for element to be clickable
    private void WaitForElementToBeClickable(By by){
        try {
            wait.until(ExpectedConditions.elementToBeClickable(by));
            log.info("Waiting for element to be clickable");
        } catch (Exception e) {
            log.error("Element is not clickable " + e.getMessage());
        }
    }

    //Wait for element to be visible
    private void WaitForElementToBeVisible(By by){
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(by));
            log.info("Waiting for element " + getElementDescription(by) + " to be visible");
        } catch (Exception e) {
            log.error("Element is not visible " + e.getMessage());
        }
    }

    //Method to click an element
    public void click(By by){
        try {
            WaitForElementToBeClickable(by);
            driver.findElement(by).click();
            log.info("Clicked element ---->" + getElementDescription(by));
        } catch (Exception e) {
            log.error("Element cannot be clicked " + e.getMessage());
        }
    }

    //Method to enter text into an input field
    public void enterText(By by, String text){
        try {
            WaitForElementToBeVisible(by);
            driver.findElement(by).clear();
            driver.findElement(by).sendKeys(text);
            log.info("Entered text ----> " + text + " into " + getElementDescription(by));
        } catch (Exception e) {
            log.error("Unable to enter text " + e.getMessage());
        }
    }

    //Method to get text from an input field
    public String getText(By by){
        try {
            WaitForElementToBeVisible(by);
            String text;
            text = driver.findElement(by).getText();
            log.info("Found text " + text);
            return text;
        } catch (Exception e) {
            log.error("Unable to get text " + e.getMessage());
        }
        return null;
    }

    //Method to compare two texts
    public boolean compareText(By by, String expectedText){
        try {
            WaitForElementToBeVisible(by);
            String actualText = getText(by);
            if (actualText.equals(expectedText)) {
                log.info("Texts matching: " + actualText + " equals " + expectedText);
                return true;
            } else  {
                log.error("Texts not matching: " + actualText + " not equals " + expectedText);
                return false;
            }
        } catch (Exception e) {
            log.error("Unable to compare text " + e.getMessage());
        }
        return false;
    }

    //Method to check if an element is displayed
    public boolean isDisplayed(By by){
        try {
            WaitForElementToBeVisible(by);
            boolean displayed;
            displayed = driver.findElement(by).isDisplayed();
            log.info("Displayed with " +getElementDescription(by) + " is " + displayed);
            return displayed;
        } catch (Exception e) {
            log.error("Unable to display text " + e.getMessage());
            return false;
        }
    }

    //Scroll to an element
    public void scrollToElement(By by){
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(by);
            js.executeScript("arguments[0],scrollIntoView(true);", element);
            log.info("Scroll to element");
        } catch (Exception e) {
            log.error("Unable to scroll to element " + e.getMessage());
        }
    }

    //Method to get the description of an element with By locator
    public String getElementDescription(By locator){
        //Check for null driver or locator to avoid null pointer exception
        if (driver == null)
            return "driver is null";
        if(locator == null)
            return "locator is null";
        //Find the element using the locator
        try {
            WebElement element = driver.findElement(locator);
            //Get element attribute
            String name = element.getDomAttribute("name");
            String id = element.getDomAttribute("id");
            String className = element.getDomAttribute("class");
            String placeHolder = element.getDomAttribute("placeholder");
            String text = element.getText();

            //Return description based on element attribute
            if (isNotEmpty(name)){
                return "Element with name: " + name;
            }else if (isNotEmpty(id)){
                return "Element with id: " + id;
            }else if (isNotEmpty(className)){
                return "Element with class: " + className;
            }else if (isNotEmpty(placeHolder)){
                return "Element with placeholder: " + placeHolder;
            }else if (isNotEmpty(text)){
                return "Element with text: " + truncate(text, 20);
            }
        } catch (Exception e) {
            log.info("Unable to get description of element " + e.getMessage());
        }
        return "Description fetched";
    }

    //Utility method to check string is not null or empty
    private boolean isNotEmpty(String value){
        return value != null && !value.isEmpty();
    }
    //Utility method to truncate long text
    private String truncate(String text, int maxLength){
        if (text == null || text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength) + "...";
    }


}
