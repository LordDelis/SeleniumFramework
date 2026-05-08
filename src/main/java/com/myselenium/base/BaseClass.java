package com.myselenium.base;

import com.myselenium.actionDriver.ActionDriver;
import com.myselenium.utility.LoggerManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

public class BaseClass {

    private static Properties prop; //why did we make it static before the dummyTest2 run
    private static WebDriver driver;
    private static ActionDriver actionDriver;
    public static final Logger log = LoggerManager.getLogs(BaseClass.class);

    //Load config file
    @BeforeSuite
    public void loadConfig() throws IOException {
        prop = new Properties();
        FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
        prop.load(fis);
        log.info("Config file loaded gracefully ✅✅");
    }

    @BeforeMethod
    public void setUp() {
        log.info("Setting up web driver for: " + this.getClass().getSimpleName());
        launchBrowser();
        configureBrowser();
        staticWait(5);
        log.info("Web driver has been initialized and Browser maximized");
//        log.trace("This ia a trace message");
//        log.error("This ia an error message");
//        log.debug("This ia a debug message");
//        log.fatal("This ia a fatal message");
//        log.warn("This ia a warning message");

        //Initialize ActionDriver only once
        if (actionDriver == null) {
            actionDriver = new ActionDriver(driver);
            log.info("Action Driver instance is created");
        }

    }

    //Initialize the webDriver based on the browser defined in config.properties file
    private void launchBrowser() {

        String browser = prop.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
            log.info("Chrome Driver instance is created");
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
            log.info("FireFox Driver instance is created");
        }else if (browser.equalsIgnoreCase("ie")) {
            driver = new InternetExplorerDriver();
            log.info("Internet explorer Driver instance is created");
        }else if (browser.equalsIgnoreCase("safari")) {
            driver = new SafariDriver();
            log.info("Safari Driver instance is created");
        }else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
            log.info("Edge Driver instance is created");
        } else {
            throw new IllegalArgumentException("Browser not supported");
        }
    }

    //Configure browser settings
    private void configureBrowser() {

        //Implicit wait
        int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        //Maximize the browser
        driver.manage().window().maximize();

        //Navigate to URL
        try {
            driver.get(prop.getProperty("url"));
        } catch (Exception e) {
            log.error("Failed to navigate to " + prop.getProperty("url") + " : " + e.getMessage());
        }

    }

    //static wait for pause
    public void staticWait(int seconds) {
        LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
    }

    //Get property file
    public static Properties getProp() {
        return prop;
    }

    //Get web driver
    public static WebDriver getDriver() {
        if (driver == null) {
            log.error("Driver not initialized");
            throw new IllegalStateException("WebDriver not initialized");
        }
        return driver;
    }

    //Get action driver
    public static ActionDriver getActionDriver() {
        if (actionDriver == null) {
            System.out.println("ActionDriver not initialized");
            throw new IllegalStateException("ActionDriver not initialized");
        }
        return actionDriver;
    }


    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                log.error("Failed to quit driver: " + e.getMessage());
            }
        }
        log.info("Graceful shutdown");
    }

}
