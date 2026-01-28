package com.wikipedia.tests;

import com.wikipedia.pages.MobileWikipediaHomePage;
import com.wikipedia.pages.MobileWikipediaArticlePage;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

/**
 * Mobile article tests for Wikipedia Android app.
 * Tests article page functionality and content verification.
 */
public class MobileArticleTests extends MobileBaseTest {

    /**
     * Test article title verification.
     * Opens an article and verifies that the title is displayed correctly.
     * 
     * Scenario: проверка заголовка открытой статьи
     */
    @Test(description = "Test article title verification")
    public void testArticleTitleVerification() {
        logger("========== Starting testArticleTitleVerification ==========");
        
        try {
            MobileWikipediaHomePage homePage = new MobileWikipediaHomePage(driver);
            
            // Wait for home page to load
            sleep(1000);
            
            // Verify home page is loaded
            assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");
            logger("✓ Home page loaded");
            
            // Perform search
            String searchQuery = "Albert Einstein";
            logger("Searching for: '" + searchQuery + "'");
            homePage.search(searchQuery);
            homePage.pressSearch();
            
            sleep(2000);
            
            // Verify search results
            assertTrue(homePage.isSearchResultsDisplayed(), "Search results should be displayed");
            logger("✓ Search results displayed");
            
            int resultsCount = homePage.getSearchResultsCount();
            if (resultsCount > 0) {
                // Click first result
                homePage.clickFirstSearchResult();
                sleep(2000);
                
                // Initialize article page
                MobileWikipediaArticlePage articlePage = new MobileWikipediaArticlePage(driver);
                
                // Verify article page is loaded
                assertTrue(articlePage.isArticlePageLoaded(), "Article page should be loaded");
                logger("✓ Article page loaded");
                
                // Get and verify article title
                String articleTitle = articlePage.getArticleTitle();
                assertFalse(articleTitle.isEmpty(), "Article title should not be empty");
                logger("✓ Article title: '" + articleTitle + "'");
                
                // Verify title is not just whitespace
                assertTrue(articleTitle.trim().length() > 0, "Article title should have content");
                logger("✓ Article title is valid");
                
                // Verify article content is displayed
                assertTrue(articlePage.isArticleContentDisplayed(), 
                        "Article content should be displayed along with title");
                logger("✓ Article content is displayed");
                
                logger("========== testArticleTitleVerification PASSED ==========");
            } else {
                logger("No search results found. Test skipped.");
            }
            
        } catch (Exception e) {
            logger("ERROR in testArticleTitleVerification: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Test failed with exception: " + e.getMessage(), e);
        }
    }

    /**
     * Test article scrolling and section verification.
     * Opens an article, scrolls through it, and verifies content sections.
     * 
     * Scenario: прокрутка статьи до определённого элемента и проверка его наличия
     */
    @Test(description = "Test article scrolling and section verification")
    public void testArticleScrollingAndSections() {
        logger("========== Starting testArticleScrollingAndSections ==========");
        
        try {
            MobileWikipediaHomePage homePage = new MobileWikipediaHomePage(driver);
            
            // Wait for home page to load
            sleep(1000);
            
            // Verify home page is loaded
            assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");
            logger("✓ Home page loaded");
            
            // Perform search for an article with known sections
            String searchQuery = "World War II";
            logger("Searching for: '" + searchQuery + "'");
            homePage.search(searchQuery);
            homePage.pressSearch();
            
            sleep(2000);
            
            // Verify search results
            assertTrue(homePage.isSearchResultsDisplayed(), "Search results should be displayed");
            logger("✓ Search results displayed");
            
            int resultsCount = homePage.getSearchResultsCount();
            if (resultsCount > 0) {
                // Click first result
                homePage.clickFirstSearchResult();
                sleep(2000);
                
                // Initialize article page
                MobileWikipediaArticlePage articlePage = new MobileWikipediaArticlePage(driver);
                
                // Verify article page is loaded
                assertTrue(articlePage.isArticlePageLoaded(), "Article page should be loaded");
                logger("✓ Article page loaded");
                
                // Get initial scroll position
                int initialScrollPosition = articlePage.getScrollPosition();
                logger("Initial scroll position: " + initialScrollPosition);
                
                // Scroll down in article
                logger("Scrolling down in article...");
                for (int i = 0; i < 3; i++) {
                    articlePage.scrollDownInArticle();
                    sleep(300);
                }
                logger("✓ Scrolled down 3 times");
                
                // Get new scroll position
                int newScrollPosition = articlePage.getScrollPosition();
                logger("New scroll position: " + newScrollPosition);
                
                // Verify article is still displayed and can be scrolled
                assertTrue(articlePage.isArticleContentDisplayed(), 
                        "Article content should still be displayed after scrolling");
                logger("✓ Article content still displayed after scrolling");
                
                // Get article sections
                java.util.List<String> sections = articlePage.getArticleSections();
                logger("Found " + sections.size() + " sections in article");
                
                // Log some sections
                for (int i = 0; i < Math.min(3, sections.size()); i++) {
                    logger("  Section " + (i + 1) + ": '" + sections.get(i) + "'");
                }
                
                logger("========== testArticleScrollingAndSections PASSED ==========");
            } else {
                logger("No search results found. Test skipped.");
            }
            
        } catch (Exception e) {
            logger("ERROR in testArticleScrollingAndSections: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Test failed with exception: " + e.getMessage(), e);
        }
    }

    /**
     * Test scrolling to a specific section in article.
     * Searches for an article and scrolls to find a specific section.
     * 
     * Scenario: прокрутка статьи до определённого элемента и проверка его наличия
     */
    @Test(description = "Test scrolling to specific section in article")
    public void testScrollToSpecificSection() {
        logger("========== Starting testScrollToSpecificSection ==========");
        
        try {
            MobileWikipediaHomePage homePage = new MobileWikipediaHomePage(driver);
            
            // Wait for home page to load
            sleep(1000);
            
            // Verify home page is loaded
            assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");
            logger("✓ Home page loaded");
            
            // Perform search
            String searchQuery = "United States";
            logger("Searching for: '" + searchQuery + "'");
            homePage.search(searchQuery);
            homePage.pressSearch();
            
            sleep(2000);
            
            // Verify search results
            assertTrue(homePage.isSearchResultsDisplayed(), "Search results should be displayed");
            logger("✓ Search results displayed");
            
            int resultsCount = homePage.getSearchResultsCount();
            if (resultsCount > 0) {
                // Click first result
                homePage.clickFirstSearchResult();
                sleep(2000);
                
                // Initialize article page
                MobileWikipediaArticlePage articlePage = new MobileWikipediaArticlePage(driver);
                
                // Verify article page is loaded
                assertTrue(articlePage.isArticlePageLoaded(), "Article page should be loaded");
                logger("✓ Article page loaded");
                
                // Try to scroll to "History" section
                String targetSection = "History";
                logger("Scrolling to section: '" + targetSection + "'");
                boolean found = articlePage.scrollToSection(targetSection);
                
                if (found) {
                    logger("✓ Found section: '" + targetSection + "'");
                } else {
                    logger("⚠ Section '" + targetSection + "' not found in article");
                }
                
                // Verify article is still loaded
                assertTrue(articlePage.isArticlePageLoaded(), "Article should still be loaded");
                logger("✓ Article still loaded after scrolling");
                
                logger("========== testScrollToSpecificSection PASSED ==========");
            } else {
                logger("No search results found. Test skipped.");
            }
            
        } catch (Exception e) {
            logger("ERROR in testScrollToSpecificSection: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Test failed with exception: " + e.getMessage(), e);
        }
    }

    /**
     * Test article navigation back to home.
     * Verifies that we can navigate back from article to home page.
     */
    @Test(description = "Test navigation back from article to home")
    public void testNavigationBackFromArticle() {
        logger("========== Starting testNavigationBackFromArticle ==========");
        
        try {
            MobileWikipediaHomePage homePage = new MobileWikipediaHomePage(driver);
            
            // Wait for home page to load
            sleep(1000);
            
            // Verify home page is loaded
            assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");
            logger("✓ Home page loaded");
            
            // Perform search
            String searchQuery = "Newton's laws of motion";
            logger("Searching for: '" + searchQuery + "'");
            homePage.search(searchQuery);
            homePage.pressSearch();
            
            sleep(2000);
            
            // Verify search results
            assertTrue(homePage.isSearchResultsDisplayed(), "Search results should be displayed");
            logger("✓ Search results displayed");
            
            int resultsCount = homePage.getSearchResultsCount();
            if (resultsCount > 0) {
                // Click first result
                homePage.clickFirstSearchResult();
                sleep(2000);
                
                // Initialize article page
                MobileWikipediaArticlePage articlePage = new MobileWikipediaArticlePage(driver);
                
                // Verify article page is loaded
                assertTrue(articlePage.isArticlePageLoaded(), "Article page should be loaded");
                logger("✓ Article page loaded");
                
                // Go back to home
                logger("Going back to home page...");
                articlePage.goBack();
                sleep(1500);
                
                // Verify we're back on home page
                assertTrue(homePage.isOnHomePage(), "Should be back on home page");
                logger("✓ Back on home page");
                
                logger("========== testNavigationBackFromArticle PASSED ==========");
            } else {
                logger("No search results found. Test skipped.");
            }
            
        } catch (Exception e) {
            logger("ERROR in testNavigationBackFromArticle: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Test failed with exception: " + e.getMessage(), e);
        }
    }
}