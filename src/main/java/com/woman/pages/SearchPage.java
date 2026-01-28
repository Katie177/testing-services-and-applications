package com.woman.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

/**
 * SearchPage class for woman.ru website.
 * Handles search results page interactions.
 */
public class SearchPage extends BasePage {

    // Search results containers
    @FindBy(css = ".search-results, .results, .search-list, [class*='result'], [class*='item']")
    private List<WebElement> searchResults;

    // Search title/header
    @FindBy(css = ".search-title, .results-title, h1")
    private WebElement searchTitle;

    // No results message
    @FindBy(css = ".no-results, .empty-results, [class*='empty']")
    private WebElement noResultsMessage;

    // Search input field
    @FindBy(css = "input[type='search']")
    private WebElement searchInput;

    /**
     * Constructor for SearchPage.
     *
     * @param driver The WebDriver instance.
     */
    public SearchPage(WebDriver driver) {
        super(driver);
        System.out.println("SearchPage initialized for URL: " + driver.getCurrentUrl());
    }

    /**
     * Checks if search has results.
     *
     * @return True if search results are present, false otherwise.
     */
    public boolean hasSearchResults() {
        try {
            // Try to find search result items with multiple selectors
            List<WebElement> results = driver.findElements(By.cssSelector(
                    ".search-results, .results, .result-item, .search-item, " +
                    ".card, .post-item, .news-item, [class*='article']"
            ));
            return !results.isEmpty();
        } catch (Exception e) {
            System.out.println("Error checking search results: " + e.getMessage());
            return false;
        }
    }

    /**
     * Gets the count of search results.
     *
     * @return The number of search results found.
     */
    public int getSearchResultsCount() {
        try {
            List<WebElement> results = driver.findElements(By.cssSelector(
                    ".search-results, .results, .result-item, .search-item, " +
                    ".card, .post-item, .news-item, [class*='article']"
            ));
            return results.size();
        } catch (Exception e) {
            System.out.println("Error getting search results count: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Checks if no results message is displayed.
     *
     * @return True if no results message is displayed, false otherwise.
     */
    public boolean isNoResultsMessageDisplayed() {
        try {
            // Try multiple selectors for no results message
            List<WebElement> messages = driver.findElements(By.xpath(
                    "//*[contains(text(), 'результатов') or contains(text(), 'не найдено') or " +
                    "contains(text(), 'по вашему запросу')]"
            ));
            return !messages.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the search results title/header.
     *
     * @return The search title text.
     */
    public String getSearchTitle() {
        try {
            return getText(searchTitle);
        } catch (Exception e) {
            System.out.println("Error getting search title: " + e.getMessage());
            return "";
        }
    }

    /**
     * Clicks on the first search result.
     */
    public void clickFirstResult() {
        try {
            List<WebElement> results = driver.findElements(By.cssSelector(
                    ".search-results, .results, .result-item, .search-item, " +
                    ".card, .post-item, .news-item, [class*='article']"
            ));
            
            if (!results.isEmpty()) {
                WebElement firstResult = results.get(0);
                scrollToElement(firstResult);
                Thread.sleep(500);
                click(firstResult);
                waitForPageLoad();
                System.out.println("Clicked on first search result");
            } else {
                System.out.println("No search results found to click");
            }
        } catch (Exception e) {
            System.out.println("Error clicking first result: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Checks if current page is a search results page.
     *
     * @return True if on search page, false otherwise.
     */
    public boolean isSearchPage() {
        String currentUrl = driver.getCurrentUrl();
        String pageTitle = driver.getTitle().toLowerCase();
        
        boolean isSearchUrl = currentUrl.contains("search") || currentUrl.contains("q=");
        boolean isSearchTitle = pageTitle.contains("поиск") || pageTitle.contains("search");
        
        System.out.println("isSearchPage - URL contains 'search': " + isSearchUrl + ", Title contains 'поиск': " + isSearchTitle);
        
        return isSearchUrl || isSearchTitle;
    }
}