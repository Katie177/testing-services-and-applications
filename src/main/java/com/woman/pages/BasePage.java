package com.woman.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.woman.utils.TestConfig;
import java.time.Duration;
import java.util.List;

/**
 * Base page class with common methods for all page objects.
 * Provides WebDriver utilities and element interactions.
 */
public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected WebDriverWait shortWait;

    /**
     * Constructor for BasePage.
     *
     * @param driver The WebDriver instance.
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.getTimeout()));
        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        PageFactory.initElements(driver, this);
    }

    /**
     * Clicks on a web element with retry using JavaScript if standard click fails.
     *
     * @param element The WebElement to click.
     */
    protected void click(WebElement element) {
        try {
            shortWait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (Exception e) {
            System.out.println("Standard click failed, using JavaScript click");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    /**
     * Types text into a web element.
     *
     * @param element The WebElement to type into.
     * @param text The text to type.
     */
    protected void type(WebElement element, String text) {
        shortWait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Checks if a web element is displayed.
     *
     * @param element The WebElement to check.
     * @return True if element is displayed, false otherwise.
     */
    protected boolean isElementDisplayed(WebElement element) {
        try {
            shortWait.until(ExpectedConditions.visibilityOf(element));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets text from a web element.
     *
     * @param element The WebElement to get text from.
     * @return The text content of the element.
     */
    protected String getText(WebElement element) {
        return shortWait.until(ExpectedConditions.visibilityOf(element)).getText();
    }

    /**
     * Scrolls to a specific element on the page.
     *
     * @param element The WebElement to scroll to.
     */
    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Waits for the page to fully load with improved timeout handling.
     * Optimized to wait for 'interactive' state for faster loading.
     * Catches TimeoutException and continues instead of failing.
     */
    protected void waitForPageLoad() {
        try {
            // Use shorter timeout for initial check
            WebDriverWait shortWaitForLoad = new WebDriverWait(driver, Duration.ofSeconds(10));
            shortWaitForLoad.until(webDriver -> {
                String readyState = (String) ((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState");
                return readyState != null && (readyState.equals("interactive") || readyState.equals("complete"));
            });
            System.out.println("Page load completed successfully");
        } catch (TimeoutException e) {
            System.out.println("Page load timeout - document.readyState: " + getDocumentReadyState());
            System.out.println("Continuing with test despite timeout...");
            // Don't throw exception, just log and continue
        } catch (Exception e) {
            System.out.println("Error waiting for page load: " + e.getMessage());
            // Don't throw exception, just log and continue
        }
    }
    
    /**
     * Gets the current document ready state for debugging.
     *
     * @return The document readyState value.
     */
    private String getDocumentReadyState() {
        try {
            return (String) ((JavascriptExecutor) driver).executeScript("return document.readyState");
        } catch (Exception e) {
            return "unknown";
        }
    }

    /**
     * Finds a single web element by locator.
     *
     * @param locator The By locator to search with.
     * @return The found WebElement.
     */
    protected WebElement findElement(By locator) {
        return shortWait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Finds multiple web elements by locator.
     *
     * @param locator The By locator to search with.
     * @return A list of found WebElements.
     */
    protected List<WebElement> findElements(By locator) {
        return shortWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }
}