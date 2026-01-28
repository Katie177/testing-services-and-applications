package com.wikipedia.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Mobile article page class for Wikipedia Android app.
 * Handles interactions with article pages in Wikipedia app.
 */
public class MobileWikipediaArticlePage extends MobileBasePage {

    // Article title
    @FindBy(id = "org.wikipedia:id/page_title")
    private WebElement articleTitle;

    // Article content
    @FindBy(id = "org.wikipedia:id/page_contents_container")
    private WebElement articleContent;

    // Article lead section
    @FindBy(xpath = "//android.view.View[@content-desc]")
    private WebElement leadSection;

    // Back button
    @FindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement backButton;

    /**
     * Constructor for MobileWikipediaArticlePage.
     *
     * @param driver The AndroidDriver instance.
     */
    public MobileWikipediaArticlePage(AndroidDriver driver) {
        super(driver);
        logger("MobileWikipediaArticlePage initialized");
    }

    /**
     * Checks if article page is loaded.
     * Verifies that article title is displayed.
     *
     * @return True if article page is loaded, false otherwise.
     */
    public boolean isArticlePageLoaded() {
        try {
            logger("Checking if article page is loaded...");
            
            // Check if article title is visible
            List<WebElement> titleElements = driver.findElements(By.xpath(
                    "//android.widget.TextView[@resource-id='org.wikipedia:id/page_title']"
            ));
            
            if (!titleElements.isEmpty()) {
                String title = titleElements.get(0).getText();
                logger("Article page loaded - Title: '" + title + "'");
                return true;
            }
            
            // Alternative check - look for page content
            List<WebElement> contentElements = driver.findElements(By.xpath(
                    "//android.view.View[@resource-id='org.wikipedia:id/page_contents_container']"
            ));
            
            boolean loaded = !contentElements.isEmpty();
            logger("Article page loaded (by content): " + loaded);
            return loaded;
            
        } catch (Exception e) {
            logger("Error checking if article page is loaded: " + e.getMessage());
            return false;
        }
    }

    /**
     * Gets the article title.
     *
     * @return The article title text.
     */
    public String getArticleTitle() {
        try {
            List<WebElement> titleElements = driver.findElements(By.xpath(
                    "//android.widget.TextView[@resource-id='org.wikipedia:id/page_title']"
            ));
            
            if (!titleElements.isEmpty()) {
                String title = titleElements.get(0).getText();
                logger("Article title: '" + title + "'");
                return title;
            }
            
            logger("Article title not found");
            return "";
            
        } catch (Exception e) {
            logger("Error getting article title: " + e.getMessage());
            return "";
        }
    }

    /**
     * Checks if article content is displayed.
     *
     * @return True if article content is visible, false otherwise.
     */
    public boolean isArticleContentDisplayed() {
        try {
            logger("Checking if article content is displayed...");
            
            List<WebElement> contentElements = driver.findElements(By.xpath(
                    "//android.view.View[@resource-id='org.wikipedia:id/page_contents_container']"
            ));
            
            boolean displayed = !contentElements.isEmpty();
            logger("Article content displayed: " + displayed);
            return displayed;
            
        } catch (Exception e) {
            logger("Error checking article content: " + e.getMessage());
            return false;
        }
    }

    /**
     * Scrolls down in the article to read more content.
     * Performs swipe up action to scroll down.
     */
    public void scrollDownInArticle() {
        try {
            logger("Scrolling down in article...");
            swipeUp();
            sleep(500);
        } catch (Exception e) {
            logger("Error scrolling down in article: " + e.getMessage());
        }
    }

    /**
     * Scrolls up in the article.
     * Performs swipe down action to scroll up.
     */
    public void scrollUpInArticle() {
        try {
            logger("Scrolling up in article...");
            swipeDown();
            sleep(500);
        } catch (Exception e) {
            logger("Error scrolling up in article: " + e.getMessage());
        }
    }

    /**
     * Scrolls to a specific element in the article.
     * Keeps swiping up until the element is visible.
     *
     * @param sectionName The name/text of the section to scroll to.
     * @return True if element was found and scrolled to, false otherwise.
     */
    public boolean scrollToSection(String sectionName) {
        try {
            logger("Scrolling to section: '" + sectionName + "'");
            
            int maxAttempts = 10;
            int attempts = 0;
            
            while (attempts < maxAttempts) {
                // Check if section is visible
                List<WebElement> sectionElements = driver.findElements(By.xpath(
                        "//android.widget.TextView[contains(@text, '" + sectionName + "')]"
                ));
                
                if (!sectionElements.isEmpty()) {
                    logger("Section '" + sectionName + "' found after " + attempts + " scrolls");
                    return true;
                }
                
                swipeUp();
                attempts++;
                sleep(300);
            }
            
            logger("Section '" + sectionName + "' not found after " + maxAttempts + " attempts");
            return false;
            
        } catch (Exception e) {
            logger("Error scrolling to section: " + e.getMessage());
            return false;
        }
    }

    /**
     * Gets all section headings in the article.
     *
     * @return A list of section heading texts.
     */
    public List<String> getArticleSections() {
        try {
            logger("Getting article sections...");
            
            List<WebElement> sectionElements = driver.findElements(By.xpath(
                    "//android.widget.TextView[@resource-id='org.wikipedia:id/heading']"
            ));
            
            java.util.List<String> sections = new java.util.ArrayList<>();
            for (WebElement element : sectionElements) {
                String sectionText = element.getText();
                if (!sectionText.isEmpty()) {
                    sections.add(sectionText);
                    logger("Found section: '" + sectionText + "'");
                }
            }
            
            logger("Total sections found: " + sections.size());
            return sections;
            
        } catch (Exception e) {
            logger("Error getting article sections: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }

    /**
     * Checks if a specific section exists in the article.
     *
     * @param sectionName The name of the section to look for.
     * @return True if section exists, false otherwise.
     */
    public boolean doesSectionExist(String sectionName) {
        try {
            logger("Checking if section exists: '" + sectionName + "'");
            
            List<WebElement> sectionElements = driver.findElements(By.xpath(
                    "//android.widget.TextView[contains(@text, '" + sectionName + "')]"
            ));
            
            boolean exists = !sectionElements.isEmpty();
            logger("Section '" + sectionName + "' exists: " + exists);
            return exists;
            
        } catch (Exception e) {
            logger("Error checking section existence: " + e.getMessage());
            return false;
        }
    }

    /**
     * Gets the current scroll position.
     *
     * @return The Y position of the scroll.
     */
    public int getScrollPosition() {
        try {
            // Get the position of the first visible element
            List<WebElement> elements = driver.findElements(By.xpath(
                    "//android.view.View[@resource-id='org.wikipedia:id/page_contents_container']"
            ));
            
            if (!elements.isEmpty()) {
                int position = elements.get(0).getLocation().getY();
                logger("Current scroll position: " + position);
                return position;
            }
            
            return 0;
        } catch (Exception e) {
            logger("Error getting scroll position: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Goes back to previous page.
     * Clicks the back button.
     */
    public void goBack() {
        try {
            logger("Going back to previous page...");
            
            List<WebElement> backElements = driver.findElements(By.xpath(
                    "//android.widget.ImageButton[@content-desc='Navigate up']"
            ));
            
            if (!backElements.isEmpty()) {
                backElements.get(0).click();
                sleep(500);
                logger("Clicked back button");
            } else {
                // Alternative: use device back button
                driver.executeScript("mobile: keyevent", java.util.Map.of("keycode", 4)); // Back key
                logger("Pressed back key");
            }
            
        } catch (Exception e) {
            logger("Error going back: " + e.getMessage());
        }
    }

    /**
     * Checks if the current activity is an article page.
     *
     * @return True if on article page, false otherwise.
     */
    public boolean isOnArticlePage() {
        try {
            String currentActivity = getCurrentActivity();
            boolean isArticle = currentActivity.contains("PageActivity");
            logger("Current activity: " + currentActivity + ", is article: " + isArticle);
            return isArticle;
        } catch (Exception e) {
            logger("Error checking if on article page: " + e.getMessage());
            return false;
        }
    }
}