package com.wikipedia.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Mobile home page class for Wikipedia Android app.
 * Handles interactions with the main screen of Wikipedia app.
 */
public class MobileWikipediaHomePage extends MobileBasePage {

    // Search field
    @FindBy(id = "org.wikipedia:id/search_container")
    private WebElement searchContainer;

    @FindBy(id = "org.wikipedia:id/search_src_text")
    private WebElement searchInput;

    @FindBy(xpath = "//android.widget.FrameLayout[@resource-id='org.wikipedia:id/search_container']")
    private WebElement searchField;

    // Main content area
    @FindBy(id = "org.wikipedia:id/main_content")
    private WebElement mainContent;

    // Featured articles section
    @FindBy(id = "org.wikipedia:id/featured_article_card")
    private WebElement featuredArticle;

    // Language selector
    @FindBy(id = "org.wikipedia:id/main_drawer_account_container")
    private WebElement languageMenu;

    // Tab navigation
    @FindBy(id = "org.wikipedia:id/bottom_navigation_view")
    private WebElement bottomNavigation;

    /**
     * Constructor for MobileWikipediaHomePage.
     *
     * @param driver The AndroidDriver instance.
     */
    public MobileWikipediaHomePage(AndroidDriver driver) {
        super(driver);
        logger("MobileWikipediaHomePage initialized");
    }

    /**
     * Checks if home page is loaded.
     * Verifies that main content is displayed.
     *
     * @return True if home page is loaded, false otherwise.
     */
    public boolean isHomePageLoaded() {
        try {
            logger("Checking if home page is loaded...");
            
            // Check if search field is visible
            List<WebElement> searchElements = driver.findElements(By.xpath(
                    "//android.view.View[@content-desc='Search Wikipedia']"
            ));
            
            if (!searchElements.isEmpty()) {
                logger("Home page loaded - search field found");
                return true;
            }
            
            // Alternative check
            List<WebElement> mainContent = driver.findElements(By.id("org.wikipedia:id/main_content"));
            boolean loaded = !mainContent.isEmpty();
            logger("Home page loaded: " + loaded);
            return loaded;
            
        } catch (Exception e) {
            logger("Error checking if home page is loaded: " + e.getMessage());
            return false;
        }
    }

    /**
     * Performs a search for a given query.
     * Clicks on search field and types the query.
     *
     * @param query The search query to enter.
     */
    public void search(String query) {
        try {
            logger("Searching for: '" + query + "'");
            
            // Click on search field
            List<WebElement> searchElements = driver.findElements(By.xpath(
                    "//android.view.View[@content-desc='Search Wikipedia']"
            ));
            
            if (!searchElements.isEmpty()) {
                searchElements.get(0).click();
                logger("Clicked on search field");
                sleep(500);
            }
            
            // Find search input and type query
            List<WebElement> inputElements = driver.findElements(By.xpath(
                    "//android.widget.EditText[@resource-id='org.wikipedia:id/search_src_text']"
            ));
            
            if (!inputElements.isEmpty()) {
                WebElement input = inputElements.get(0);
                input.clear();
                input.sendKeys(query);
                logger("Typed query: '" + query + "'");
                sleep(800);
            } else {
                // Try alternative search method
                List<WebElement> altSearch = driver.findElements(By.xpath(
                        "//android.widget.EditText"
                ));
                
                if (!altSearch.isEmpty()) {
                    WebElement input = altSearch.get(0);
                    input.clear();
                    input.sendKeys(query);
                    logger("Typed query using alternative method: '" + query + "'");
                    sleep(800);
                }
            }
            
        } catch (Exception e) {
            logger("Error searching: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Gets the current search query from search field.
     *
     * @return The current search query text.
     */
    public String getSearchQuery() {
        try {
            List<WebElement> inputElements = driver.findElements(By.xpath(
                    "//android.widget.EditText[@resource-id='org.wikipedia:id/search_src_text']"
            ));
            
            if (!inputElements.isEmpty()) {
                String query = inputElements.get(0).getText();
                logger("Current search query: '" + query + "'");
                return query;
            }
            return "";
        } catch (Exception e) {
            logger("Error getting search query: " + e.getMessage());
            return "";
        }
    }

    /**
     * Presses the search button to execute search.
     */
    public void pressSearch() {
        try {
            logger("Pressing search button");
            driver.executeScript("mobile: keyevent", java.util.Map.of("keycode", 66)); // Enter key
            sleep(1000);
        } catch (Exception e) {
            logger("Error pressing search: " + e.getMessage());
        }
    }

    /**
     * Checks if search results are displayed.
     *
     * @return True if search results are visible, false otherwise.
     */
    public boolean isSearchResultsDisplayed() {
        try {
            logger("Checking if search results are displayed...");
            
            List<WebElement> results = driver.findElements(By.xpath(
                    "//android.widget.LinearLayout[@resource-id='org.wikipedia:id/page_list_item_container']"
            ));
            
            boolean displayed = !results.isEmpty();
            logger("Search results displayed: " + displayed + " (" + results.size() + " items found)");
            return displayed;
            
        } catch (Exception e) {
            logger("Error checking search results: " + e.getMessage());
            return false;
        }
    }

    /**
     * Clicks on the first search result.
     */
    public void clickFirstSearchResult() {
        try {
            logger("Clicking on first search result...");
            
            List<WebElement> results = driver.findElements(By.xpath(
                    "//android.widget.LinearLayout[@resource-id='org.wikipedia:id/page_list_item_container']"
            ));
            
            if (!results.isEmpty()) {
                WebElement firstResult = results.get(0);
                
                // Get the title for logging
                try {
                    List<WebElement> titleElements = firstResult.findElements(By.xpath(
                            ".//android.widget.TextView[@resource-id='org.wikipedia:id/page_list_item_title']"
                    ));
                    if (!titleElements.isEmpty()) {
                        String title = titleElements.get(0).getText();
                        logger("Clicking on article: '" + title + "'");
                    }
                } catch (Exception e) {
                    logger("Could not get result title");
                }
                
                firstResult.click();
                sleep(1500);
                logger("Clicked on first search result");
            } else {
                logger("No search results found to click");
            }
            
        } catch (Exception e) {
            logger("Error clicking first search result: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Gets the number of search results.
     *
     * @return The number of search results found.
     */
    public int getSearchResultsCount() {
        try {
            List<WebElement> results = driver.findElements(By.xpath(
                    "//android.widget.LinearLayout[@resource-id='org.wikipedia:id/page_list_item_container']"
            ));
            
            int count = results.size();
            logger("Search results count: " + count);
            return count;
            
        } catch (Exception e) {
            logger("Error getting search results count: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Opens language settings menu.
     */
    public void openLanguageSettings() {
        try {
            logger("Opening language settings...");
            
            // Find and click on menu button (hamburger menu)
            List<WebElement> menuElements = driver.findElements(By.xpath(
                    "//android.widget.ImageButton[@content-desc='Navigate up']"
            ));
            
            if (!menuElements.isEmpty()) {
                menuElements.get(0).click();
                sleep(500);
                logger("Clicked on menu button");
            }
            
        } catch (Exception e) {
            logger("Error opening language settings: " + e.getMessage());
        }
    }

    /**
     * Checks if the app is on the home page by checking the current activity.
     *
     * @return True if on home page activity, false otherwise.
     */
    public boolean isOnHomePage() {
        try {
            String currentActivity = getCurrentActivity();
            boolean isHome = currentActivity.contains("MainActivity");
            logger("Current activity: " + currentActivity + ", is home: " + isHome);
            return isHome;
        } catch (Exception e) {
            logger("Error checking if on home page: " + e.getMessage());
            return false;
        }
    }
}