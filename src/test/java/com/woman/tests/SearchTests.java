package com.woman.tests;

import com.woman.pages.HomePage;
import com.woman.pages.SearchPage;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Search tests for woman.ru website.
 * Tests search functionality and navigation from search results.
 */
public class SearchTests extends BaseTest {

    /**
     * Test basic search functionality.
     */
    @Test(description = "Test search functionality with a popular query")
    public void testSearchFunctionality() {
        System.out.println("Starting testSearchFunctionality...");
        
        HomePage homePage = new HomePage(driver);
        homePage.open();

        sleep(200);

        // Perform search
        String searchQuery = "макияж";
        System.out.println("Searching for: " + searchQuery);
        homePage.search(searchQuery);

        SearchPage searchPage = new SearchPage(driver);

        sleep(300);

        String pageTitle = driver.getTitle();
        String pageUrl = driver.getCurrentUrl();
        
        System.out.println("Search page title: " + pageTitle);
        System.out.println("Search page URL: " + pageUrl);

        // Verify we are on search page
        assertTrue(pageUrl.contains("search") || pageUrl.contains("q="),
                "Should be on search results page. URL: " + pageUrl);

        // Verify we have results or no results message
        boolean hasResults = searchPage.hasSearchResults();
        boolean noResultsMessage = searchPage.isNoResultsMessageDisplayed();

        System.out.println("Has results: " + hasResults);
        System.out.println("No results message: " + noResultsMessage);
        System.out.println("Search results count: " + searchPage.getSearchResultsCount());

        assertTrue(hasResults || noResultsMessage,
                "Should either show results or no results message");
        
        System.out.println("testSearchFunctionality PASSED");
    }

    /**
     * Test search with empty query.
     */
    @Test(description = "Test search with empty query")
    public void testSearchWithEmptyQuery() {
        System.out.println("Starting testSearchWithEmptyQuery...");
        
        HomePage homePage = new HomePage(driver);
        homePage.open();

        sleep(200);

        // Perform search with empty query
        homePage.search("");

        sleep(200);

        String currentUrl = driver.getCurrentUrl();
        System.out.println("After empty search, URL: " + currentUrl);

        // After empty search, should be on woman.ru domain
        assertTrue(currentUrl.contains("woman.ru"),
                "Should remain on woman.ru after empty search. URL: " + currentUrl);
        
        System.out.println("testSearchWithEmptyQuery PASSED");
    }

    /**
     * Test navigation from search results to article.
     */
    @Test(description = "Test clicking on search result to navigate to article")
    public void testArticleNavigationFromSearch() {
        System.out.println("Starting testArticleNavigationFromSearch...");
        
        HomePage homePage = new HomePage(driver);
        homePage.open();

        sleep(200);

        // Perform search for a popular query
        String searchQuery = "уход за кожей";
        System.out.println("Searching for: " + searchQuery);
        homePage.search(searchQuery);

        SearchPage searchPage = new SearchPage(driver);

        sleep(300);

        // If search results are available, click on first one
        if (searchPage.hasSearchResults()) {
            String beforeClickUrl = driver.getCurrentUrl();
            System.out.println("Before click: " + beforeClickUrl);

            searchPage.clickFirstResult();

            sleep(300);

            String afterClickUrl = driver.getCurrentUrl();
            String pageTitle = driver.getTitle();

            System.out.println("After click URL: " + afterClickUrl);
            System.out.println("After click title: " + pageTitle);

            // Verify navigation occurred
            assertNotEquals(afterClickUrl, beforeClickUrl,
                    "Should navigate to article page");
            assertFalse(pageTitle.isEmpty(), "Article page should have title");
            assertTrue(afterClickUrl.contains("woman.ru"),
                    "Should stay on woman.ru domain");
            
            System.out.println("testArticleNavigationFromSearch PASSED");
        } else {
            System.out.println("No search results found for '" + searchQuery + "'. Test skipped.");
        }
    }
}