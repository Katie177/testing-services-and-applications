package com.wikipedia.tests;

import com.wikipedia.utils.MobileTestConfig;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Base test class for Appium mobile tests.
 * Initializes and manages AndroidDriver for Wikipedia app testing.
 * All mobile test classes should extend this class.
 */
public class MobileBaseTest {
    protected AndroidDriver driver;

    /**
     * Setup method that initializes AndroidDriver before each test.
     * Configures capabilities for Wikipedia app on Android emulator.
     *
     * @throws MalformedURLException if the Appium server URL is invalid.
     */
    @BeforeMethod
    public void setUp() throws MalformedURLException {
        try {
            logger("Setting up Appium AndroidDriver...");

            // Configure capabilities for Wikipedia Android app
            UiAutomator2Options options = new UiAutomator2Options();
            
            // Device configuration
            options.setPlatformName(MobileTestConfig.getPlatformName());
            options.setPlatformVersion(MobileTestConfig.getPlatformVersion());
            options.setDeviceName(MobileTestConfig.getDeviceName());
            
            // App configuration - using app package and activity
            options.setAppPackage(MobileTestConfig.getAppPackage());
            options.setAppActivity(MobileTestConfig.getAppActivity());
            
            // Alternative: use app path if app is not pre-installed
            // options.setApp(MobileTestConfig.getAppPath());
            
            // Automation engine
            options.setAutomationName("UiAutomator2");
            
            // Additional capabilities for stability
            options.setNoReset(false); // Start fresh for each test
            options.setFullReset(false);
            options.setAutoGrantPermissions(true);
            options.setNewCommandTimeout(Duration.ofSeconds(300));
            
            // Initialize driver
            URL appiumServerUrl = new URL(MobileTestConfig.getAppiumServerUrl());
            driver = new AndroidDriver(appiumServerUrl, options);
            
            // Set timeouts
            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(MobileTestConfig.getImplicitWaitTimeout()));
            
            logger("AndroidDriver initialized successfully");
            logger("Device: " + MobileTestConfig.getDeviceName());
            logger("App Package: " + MobileTestConfig.getAppPackage());
            logger("App Activity: " + MobileTestConfig.getAppActivity());
            
        } catch (MalformedURLException e) {
            logger("Error: Invalid Appium server URL - " + e.getMessage());
            throw e;
        } catch (Exception e) {
            logger("Error during setUp: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize AndroidDriver", e);
        }
    }

    /**
     * Teardown method that closes AndroidDriver after each test.
     */
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
                logger("AndroidDriver closed successfully");
            } catch (Exception e) {
                logger("Error during tearDown: " + e.getMessage());
                e.printStackTrace();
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
            logger("Sleep interrupted: " + e.getMessage());
        }
    }

    /**
     * Helper method for logging test output.
     *
     * @param message The message to log.
     */
    protected void logger(String message) {
        System.out.println("[" + Thread.currentThread().getName() + "] " + message);
    }
}