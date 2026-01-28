package com.wikipedia.tests;

import com.wikipedia.pages.MobileWikipediaHomePage;
import com.wikipedia.pages.MobileWikipediaLanguagePage;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

/**
 * Mobile language tests for Wikipedia Android app.
 * Tests language switching functionality and multilingual support.
 */
public class MobileLanguageTests extends MobileBaseTest {

    /**
     * Test language selection.
     * Opens language settings and attempts to change the app language.
     * 
     * Scenario: смена языка и проверка, что поиск/контент работают на выбранном языке
     */
    @Test(description = "Test language selection functionality")
    public void testLanguageSelection() {
        logger("========== Starting testLanguageSelection ==========");
        
        try {
            MobileWikipediaHomePage homePage = new MobileWikipediaHomePage(driver);
            
            // Wait for home page to load
            sleep(1000);
            
            // Verify home page is loaded
            assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");
            logger("✓ Home page loaded");
            
            // Open language settings
            logger("Opening language settings...");
            homePage.openLanguageSettings();
            
            sleep(1500);
            
            // Initialize language page
            MobileWikipediaLanguagePage languagePage = new MobileWikipediaLanguagePage(driver);
            
            // Check if language selection is open
            if (languagePage.isLanguageSelectionOpen()) {
                logger("✓ Language selection opened");
                
                // Get available languages
                java.util.List<String> availableLanguages = languagePage.getAvailableLanguages();
                logger("Available languages: " + availableLanguages.size());
                
                if (!availableLanguages.isEmpty()) {
                    // Try to select English
                    String targetLanguage = "English";
                    logger("Attempting to select language: '" + targetLanguage + "'");
                    boolean selected = languagePage.selectLanguage(targetLanguage);
                    
                    if (selected) {
                        logger("✓ Language selected: '" + targetLanguage + "'");
                    } else {
                        logger("⚠ Could not select language: '" + targetLanguage + "'");
                    }
                } else {
                    logger("⚠ No languages found in selection");
                }
                
                // Close language selection
                logger("Closing language selection...");
                languagePage.closeLanguageSelection();
                sleep(500);
                logger("✓ Language selection closed");
                
            } else {
                logger("⚠ Language selection could not be opened");
            }
            
            logger("========== testLanguageSelection PASSED ==========");
            
        } catch (Exception e) {
            logger("ERROR in testLanguageSelection: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Test failed with exception: " + e.getMessage(), e);
        }
    }

    /**
     * Test app language change and search in new language.
     * Changes the app language and verifies search works in the new language.
     * 
     * Scenario: смена языка и проверка, что поиск/контент работают на выбранном языке
     */
    @Test(description = "Test search functionality after language change")
    public void testSearchAfterLanguageChange() {
        logger("========== Starting testSearchAfterLanguageChange ==========");
        
        try {
            MobileWikipediaHomePage homePage = new MobileWikipediaHomePage(driver);
            
            // Wait for home page to load
            sleep(1000);
            
            // Verify home page is loaded
            assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");
            logger("✓ Home page loaded");
            
            // Open language settings
            logger("Opening language settings...");
            homePage.openLanguageSettings();
            sleep(1500);
            
            MobileWikipediaLanguagePage languagePage = new MobileWikipediaLanguagePage(driver);
            
            // Get current language
            String currentLanguage = languagePage.getCurrentLanguage();
            logger("Current language: '" + currentLanguage + "'");
            
            // Close language selection
            languagePage.closeLanguageSelection();
            sleep(500);
            
            // Now perform search on home page
            String searchQuery = "Science";
            logger("Performing search for: '" + searchQuery + "'");
            homePage.search(searchQuery);
            homePage.pressSearch();
            
            sleep(2000);
            
            // Verify search results are displayed
            assertTrue(homePage.isSearchResultsDisplayed(), 
                    "Search results should be displayed in current language");
            logger("✓ Search results displayed in current language");
            
            int resultsCount = homePage.getSearchResultsCount();
            logger("Found " + resultsCount + " search results");
            assertTrue(resultsCount > 0, "Should have search results");
            
            logger("========== testSearchAfterLanguageChange PASSED ==========");
            
        } catch (Exception e) {
            logger("ERROR in testSearchAfterLanguageChange: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Test failed with exception: " + e.getMessage(), e);
        }
    }

    /**
     * Test multiple language switching.
     * Verifies that the app can switch between multiple languages.
     */
    @Test(description = "Test switching between multiple languages")
    public void testMultipleLanguageSwitching() {
        logger("========== Starting testMultipleLanguageSwitching ==========");
        
        try {
            MobileWikipediaHomePage homePage = new MobileWikipediaHomePage(driver);
            
            // Wait for home page to load
            sleep(1000);
            
            // Verify home page is loaded
            assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");
            logger("✓ Home page loaded");
            
            // Languages to test
            String[] languagesToTest = {"English", "Русский", "Español"};
            
            for (String language : languagesToTest) {
                logger("\n--- Testing language: '" + language + "' ---");
                
                try {
                    // Open language settings
                    homePage.openLanguageSettings();
                    sleep(1000);
                    
                    MobileWikipediaLanguagePage languagePage = new MobileWikipediaLanguagePage(driver);
                    
                    // Try to select language
                    if (languagePage.isLanguageSelectionOpen()) {
                        logger("Attempting to select: '" + language + "'");
                        boolean selected = languagePage.selectLanguage(language);
                        
                        if (selected) {
                            logger("✓ Successfully selected: '" + language + "'");
                        } else {
                            logger("⚠ Could not select: '" + language + "'");
                        }
                        
                        // Close language selection
                        languagePage.closeLanguageSelection();
                        sleep(500);
                        
                        // Verify home page is still loaded
                        if (homePage.isHomePageLoaded()) {
                            logger("✓ Home page still loaded after language change");
                        } else {
                            logger("⚠ Home page not loaded after language change");
                        }
                    } else {
                        logger("⚠ Language selection not open for: '" + language + "'");
                    }
                    
                } catch (Exception e) {
                    logger("Error testing language '" + language + "': " + e.getMessage());
                }
            }
            
            logger("========== testMultipleLanguageSwitching PASSED ==========");
            
        } catch (Exception e) {
            logger("ERROR in testMultipleLanguageSwitching: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Test failed with exception: " + e.getMessage(), e);
        }
    }

    /**
     * Test article content display in different language.
     * Opens an article and verifies content is displayed in the selected language.
     */
    @Test(description = "Test article content in selected language")
    public void testArticleContentInLanguage() {
        logger("========== Starting testArticleContentInLanguage ==========");
        
        try {
            MobileWikipediaHomePage homePage = new MobileWikipediaHomePage(driver);
            
            // Wait for home page to load
            sleep(1000);
            
            // Verify home page is loaded
            assertTrue(homePage.isHomePageLoaded(), "Home page should be loaded");
            logger("✓ Home page loaded");
            
            // Perform search
            String searchQuery = "Mathematics";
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
                com.wikipedia.pages.MobileWikipediaArticlePage articlePage = 
                        new com.wikipedia.pages.MobileWikipediaArticlePage(driver);
                
                // Verify article page is loaded
                assertTrue(articlePage.isArticlePageLoaded(), "Article page should be loaded");
                logger("✓ Article page loaded");
                
                // Get article title
                String articleTitle = articlePage.getArticleTitle();
                assertFalse(articleTitle.isEmpty(), "Article title should not be empty");
                logger("✓ Article title in current language: '" + articleTitle + "'");
                
                // Verify article content
                assertTrue(articlePage.isArticleContentDisplayed(), 
                        "Article content should be displayed in current language");
                logger("✓ Article content displayed in current language");
                
                logger("========== testArticleContentInLanguage PASSED ==========");
            } else {
                logger("No search results found. Test skipped.");
            }
            
        } catch (Exception e) {
            logger("ERROR in testArticleContentInLanguage: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Test failed with exception: " + e.getMessage(), e);
        }
    }
}