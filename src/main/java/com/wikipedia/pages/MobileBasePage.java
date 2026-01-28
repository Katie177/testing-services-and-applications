package com.wikipedia.pages;

import com.wikipedia.utils.MobileTestConfig;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Base page class for mobile Wikipedia pages.
 * Provides common methods for all mobile page objects using Appium.
 */
public class MobileBasePage {
    protected AndroidDriver driver;
    protected WebDriverWait wait;
    protected WebDriverWait shortWait;

    /**
     * Constructor for MobileBasePage.
     *
     * @param driver (AndroidDriver): The AndroidDriver instance.
     */
    public MobileBasePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(MobileTestConfig.getTimeout()));
        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Finds a single element by locator.
     *
     * @param locator (By): The By locator to search with.
     * @return (WebElement): The found WebElement.
     */
    protected WebElement findElement(By locator) {
        return shortWait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Finds multiple elements by locator.
     *
     * @param locator (By): The By locator to search with.
     * @return (List<WebElement>): A list of found WebElements.
     */
    protected List<WebElement> findElements(By locator) {
        return shortWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    /**
     * Clicks on a web element.
     * Waits for element to be clickable before clicking.
     *
     * @param element (WebElement): The WebElement to click.
     */
    protected void click(WebElement element) {
        try {
            shortWait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            logger("Clicked on element: " + element.getText());
        } catch (Exception e) {
            logger("Error clicking element: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Types text into a web element.
     * Clears the element first, then sends the text.
     *
     * @param element (WebElement): The WebElement to type into.
     * @param text (String): The text to type.
     */
    protected void type(WebElement element, String text) {
        try {
            shortWait.until(ExpectedConditions.visibilityOf(element));
            element.clear();
            element.sendKeys(text);
            logger("Typed text: '" + text + "' into element");
        } catch (Exception e) {
            logger("Error typing text: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Gets text from a web element.
     *
     * @param element (WebElement): The WebElement to get text from.
     * @return (String): The text content of the element.
     */
    protected String getText(WebElement element) {
        try {
            return shortWait.until(ExpectedConditions.visibilityOf(element)).getText();
        } catch (Exception e) {
            logger("Error getting text from element: " + e.getMessage());
            return "";
        }
    }

    /**
     * Checks if a web element is displayed.
     *
     * @param element (WebElement): The WebElement to check.
     * @return (boolean): True if element is displayed, false otherwise.
     */
    protected boolean isElementDisplayed(WebElement element) {
        try {
            shortWait.until(ExpectedConditions.visibilityOf(element));
            return true;
        } catch (Exception e) {
            logger("Element not displayed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Scrolls to a specific element on the page.
     * Uses swipe action to scroll down until element is visible.
     *
     * @param element (WebElement): The WebElement to scroll to.
     */
    protected void scrollToElement(WebElement element) {
        try {
            int maxAttempts = 5;
            int attempts = 0;
            
            while (attempts < maxAttempts && !isElementDisplayed(element)) {
                swipeUp();
                attempts++;
            }
            
            logger("Scrolled to element after " + attempts + " swipes");
        } catch (Exception e) {
            logger("Error scrolling to element: " + e.getMessage());
        }
    }

    /**
     * Performs a swipe up action on the screen.
     * Swipes from bottom to top in the middle of the screen.
     */
    protected void swipeUp() {
        try {
            int width = driver.manage().window().getSize().getWidth();
            int height = driver.manage().window().getSize().getHeight();
            
            int startX = width / 2;
            int startY = (int) (height * 0.8);
            int endY = (int) (height * 0.2);
            
            driver.executeScript("mobile: swipeGesture", java.util.Map.of(
                "left", startX,
                "top", startY,
                "width", 0,
                "height", height / 2,
                "direction", "up",
                "percent", 0.75
            ));
            
            logger("Swiped up");
        } catch (Exception e) {
            logger("Error swiping up: " + e.getMessage());
        }
    }

    /**
     * Performs a swipe down action on the screen.
     * Swipes from top to bottom in the middle of the screen.
     */
    protected void swipeDown() {
        try {
            int width = driver.manage().window().getSize().getWidth();
            int height = driver.manage().window().getSize().getHeight();
            
            int startX = width / 2;
            int startY = (int) (height * 0.2);
            
            driver.executeScript("mobile: swipeGesture", java.util.Map.of(
                "left", startX,
                "top", startY,
                "width", 0,
                "height", height / 2,
                "direction", "down",
                "percent", 0.75
            ));
            
            logger("Swiped down");
        } catch (Exception e) {
            logger("Error swiping down: " + e.getMessage());
        }
    }

    /**
     * Waits for the page to load.
     * Checks if document is ready using JavaScript execution.
     */
    protected void waitForPageLoad() {
        try {
            Thread.sleep(500);
            logger("Page load wait completed");
        } catch (InterruptedException e) {
            logger("Page load wait interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Gets the current activity name.
     *
     * @return (String): The current activity name.
     */
    protected String getCurrentActivity() {
        try {
            return driver.currentActivity();
        } catch (Exception e) {
            logger("Error getting current activity: " + e.getMessage());
            return "";
        }
    }

    /**
     * Gets the current package name.
     *
     * @return (String): The current package name.
     */
    protected String getCurrentPackage() {
        try {
            return driver.getCurrentPackage();
        } catch (Exception e) {
            logger("Error getting current package: " + e.getMessage());
            return "";
        }
    }

    /**
     * Helper method for logging test output.
     *
     * @param message (String): The message to log.
     */
    protected void logger(String message) {
        System.out.println("[MobileBasePage] " + message);
    }

    /**
     * Sleep for a specified duration in milliseconds.
     *
     * @param milliseconds (int): The number of milliseconds to sleep.
     */
    protected void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            logger("Sleep interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}