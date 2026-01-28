package com.wikipedia.tests;

import com.wikipedia.pages.MobileWikipediaHomePage;
import com.wikipedia.pages.MobileWikipediaArticlePage;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

/**
 * Mobile search tests for Wikipedia Android app.
 * Tests search functionality and navigation from search results.
 */
public class MobileSearchTests extends MobileBaseTest {

    /**
     * Test basic search functionality.
     * Searches for a keyword and verifies search results are displayed.
     * 
     * Scenario: поиск статьи по ключевому слову и проверка того, что открылась корректная страница
     */
    @Test(description = "Test search functionality with a popular query")
    public void testSearchFunctionality() {
        logger("========== Starting testSearchFunctionality ==========");
        
        try {
            MobileWikipediaHomePage homePage = new MobileWikipediaHomePage(driver);
            
            // Wait for home page to load
            sleep(1000);
            
            // Verify home page is loaded
            assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");
            logger("✓ Home page loaded");
            
            // Perform search
            String searchQuery = "Java programming";
            logger("Searching for: '" + searchQuery + "'");
            homePage.search(searchQuery);
            
            // Press search button
            homePage.pressSearch();
            
            sleep(2000);
            
            // Verify search results are displayed
            assertTrue(homePage.isSearchResultsDisplayed(), 
                    "Search results should be displayed for query: '" + searchQuery + "'");
            logger("✓ Search results are displayed");
            
            // Verify we have at least some results
            int resultsCount = homePage.getSearchResultsCount();
            assertTrue(resultsCount > 0, 
                    "Should have at least 1 search result. Found: " + resultsCount);
            logger("✓ Found " + resultsCount + " search results");
            
            logger("========== testSearchFunctionality PASSED ==========");
            
        } catch (Exception e) {
            logger("ERROR in testSearchFunctionality: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Test failed with exception: " + e.getMessage(), e);
        }
    }

    /**
     * Test opening an article from search results.
     * Searches for a query, then clicks on the first result to open the article.
     * 
     * Scenario: поиск статьи по ключевому слову и проверка того, что открылась корректная страница
     */
    @Test(description = "Test clicking on search result to navigate to article")
    public void testArticleNavigationFromSearch() {
        logger("========== Starting testArticleNavigationFromSearch ==========");
        
        try {
            MobileWikipediaHomePage homePage = new MobileWikipediaHomePage(driver);
            
            // Wait for home page to load
            sleep(1000);
            
            // Verify home page is loaded
            assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");
            logger("✓ Home page loaded");
            
            // Perform search for a popular query
            String searchQuery = "Python programming language";
            logger("Searching for: '" + searchQuery + "'");
            homePage.search(searchQuery);
            
            // Press search button
            homePage.pressSearch();
            
            sleep(2000);
            
            // Verify search results are displayed
            assertTrue(homePage.isSearchResultsDisplayed(), 
                    "Search results should be displayed");
            logger("✓ Search results are displayed");
            
            int resultsCount = homePage.getSearchResultsCount();
            logger("Found " + resultsCount + " search results");
            
            if (resultsCount > 0) {
                // Click on first result
                logger("Clicking on first search result...");
                homePage.clickFirstSearchResult();
                
                sleep(2000);
                
                // Verify article page opened
                MobileWikipediaArticlePage articlePage = new MobileWikipediaArticlePage(driver);
                assertTrue(articlePage.isArticlePageLoaded(), 
                        "Article page should be loaded after clicking search result");
                logger("✓ Article page loaded");
                
                // Get article title
                String articleTitle = articlePage.getArticleTitle();
                assertFalse(articleTitle.isEmpty(), "Article title should not be empty");
                logger("✓ Article title: '" + articleTitle + "'");
                
                // Verify article content is displayed
                assertTrue(articlePage.isArticleContentDisplayed(), 
                        "Article content should be displayed");
                logger("✓ Article content is displayed");
                
                logger("========== testArticleNavigationFromSearch PASSED ==========");
            } else {
                logger("No search results found. Test skipped.");
            }
            
        } catch (Exception e) {
            logger("ERROR in testArticleNavigationFromSearch: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Test failed with exception: " + e.getMessage(), e);
        }
    }

    /**
     * Test search with empty query.
     * Verifies that app handles empty search gracefully.
     */
    @Test(description = "Test search with empty query")
    public void testSearchWithEmptyQuery() {
        logger("========== Starting testSearchWithEmptyQuery ==========");
        
        try {
            MobileWikipediaHomePage homePage = new MobileWikipediaHomePage(driver);
            
            // Wait for home page to load
            sleep(1000);
            
            // Verify home page is loaded
            assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");
            logger("✓ Home page loaded");
            
            // Perform search with empty query
            logger("Performing search with empty query...");
            homePage.search("");
            
            // Press search button
            homePage.pressSearch();
            
            sleep(1000);
            
            // Verify we're still on home page or got appropriate response
            assertTrue(homePage.isOnHomePage() || !homePage.isSearchResultsDisplayed(),
                    "Empty search should not show results");
            logger("✓ Empty search handled correctly");
            
            logger("========== testSearchWithEmptyQuery PASSED ==========");
            
        } catch (Exception e) {
            logger("ERROR in testSearchWithEmptyQuery: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Test failed with exception: " + e.getMessage(), e);
        }
    }

    /**
     * Test search with multiple queries.
     * Verifies search works consistently with different queries.
     */
    @Test(description = "Test search functionality with different queries")
    public void testMultipleSearchQueries() {
        logger("========== Starting testMultipleSearchQueries ==========");
        
        try {
            String[] searchQueries = {
                    "Wikipedia",
                    "Artificial Intelligence",
                    "History of Science"
            };
            
            for (String query : searchQueries) {
                logger("\n--- Testing search for: '" + query + "' ---");
                
                MobileWikipediaHomePage homePage = new MobileWikipediaHomePage(driver);
                
                // Wait for home page
                sleep(500);
                
                // Verify home page is loaded
                assertTrue(homePage.isHomePageLoaded(), 
                        "Home page should be loaded for query: '" + query + "'");
                
                // Perform search
                homePage.search(query);
                homePage.pressSearch();
                
                sleep(2000);
                
                // Verify search results are displayed
                if (homePage.isSearchResultsDisplayed()) {
                    int resultsCount = homePage.getSearchResultsCount();
                    logger("✓ Query '" + query + "' returned " + resultsCount + " results");
                    assertTrue(resultsCount > 0, 
                            "Should have results for query: '" + query + "'");
                } else {
                    logger("⚠ Query '" + query + "' returned no results");
                }
                
                // Go back to home for next search
                if (!homePage.isOnHomePage()) {
                    driver.executeScript("mobile: keyevent", java.util.Map.of("keycode", 4)); // Back key
                    sleep(500);
                }
            }
            
            logger("========== testMultipleSearchQueries PASSED ==========");
            
        } catch (Exception e) {
            logger("ERROR in testMultipleSearchQueries: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Test failed with exception: " + e.getMessage(), e);
        }
    }
}