package com.woman.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.woman.utils.TestConfig;
import java.time.Duration;

/**
 * Base test class with WebDriver setup and teardown.
 * All test classes should extend this class.
 */
public class BaseTest {
    protected WebDriver driver;

    /**
     * Setup method that initializes WebDriver before each test.
     */
    @BeforeMethod
    public void setUp() {
        try {
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            
            // Essential options for stable testing
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-translate");
            options.addArguments("--disable-default-apps");
            options.addArguments("--disable-sync");
            options.addArguments("--metrics-recording-only");
            options.addArguments("--no-default-browser-check");
            options.addArguments("--no-first-run");
            options.addArguments("--no-pings");
            
            // Disable security warnings
            options.addArguments("--remote-allow-origins=*");
            
            // Disable automation detection (W3C compliant)
            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation", "enable-logging"});
            options.setExperimentalOption("useAutomationExtension", false);

            driver = new ChromeDriver(options);

            // Set timeouts
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestConfig.getTimeout()));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(2));
            driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
            
            System.out.println("WebDriver initialized successfully");
            
        } catch (Exception e) {
            System.out.println("Error during setUp: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize WebDriver", e);
        }
    }

    /**
     * Teardown method that closes WebDriver after each test.
     */
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
                System.out.println("WebDriver closed successfully");
            } catch (Exception e) {
                System.out.println("Error during tearDown: " + e.getMessage());
            }
        }
    }

    /**
     * Helper method to pause execution.
     *
     * @param milliseconds The number of milliseconds to sleep.
     */
    protected void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}