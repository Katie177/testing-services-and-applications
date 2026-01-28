package com.woman.tests;

import com.woman.pages.HomePage;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Navigation tests for woman.ru website.
 * Tests navigation to different sections and page loading.
 */
public class NavigationTests extends BaseTest {

    /**
     * Test that home page loads correctly.
     */
    @Test(description = "Test that home page loads successfully")
    public void testHomePageLoads() {
        System.out.println("Starting testHomePageLoads...");
        
        HomePage homePage = new HomePage(driver);
        homePage.open();
        
        // Verify page elements are displayed
        assertTrue(homePage.isHeaderDisplayed(), "Header should be displayed");
        assertTrue(homePage.isNavigationDisplayed(), "Navigation should be displayed");
        assertTrue(homePage.isFooterDisplayed(), "Footer should be displayed");

        // Verify page title
        String title = homePage.getPageTitle();
        assertNotNull(title, "Page title should not be null");
        assertFalse(title.isEmpty(), "Page title should not be empty");

        // Verify URL
        String currentUrl = homePage.getCurrentUrl();
        assertNotNull(currentUrl, "Current URL should not be null");
        assertTrue(currentUrl.contains("woman.ru"), "URL should contain woman.ru");

        System.out.println("Page title: " + title);
        System.out.println("Page URL: " + currentUrl);
        System.out.println("testHomePageLoads PASSED");
    }

    /**
     * Test navigation to Beauty section.
     */
    @Test(description = "Test navigation to Beauty section")
    public void testNavigationToBeautySection() {
        System.out.println("Starting testNavigationToBeautySection...");
        
        HomePage homePage = new HomePage(driver);
        homePage.open();

        homePage.goToBeauty();

        String currentUrl = driver.getCurrentUrl();
        String pageTitle = driver.getTitle().toLowerCase();

        System.out.println("Beauty section URL: " + currentUrl);
        System.out.println("Beauty section title: " + pageTitle);

        // Assert that we navigated to beauty section
        assertTrue(currentUrl.contains("/beauty/") || 
                   currentUrl.contains("beauty") ||
                   pageTitle.contains("красот") ||
                   pageTitle.contains("beauty"),
                "Should navigate to Beauty section. Current URL: " + currentUrl);
        
        System.out.println("testNavigationToBeautySection PASSED");
    }

    /**
     * Test navigation to Fashion section.
     */
    @Test(description = "Test navigation to Fashion section")
    public void testNavigationToFashionSection() {
        System.out.println("Starting testNavigationToFashionSection...");
        
        HomePage homePage = new HomePage(driver);
        homePage.open();

        homePage.goToFashion();

        String currentUrl = driver.getCurrentUrl();
        String pageTitle = driver.getTitle().toLowerCase();

        System.out.println("Fashion section URL: " + currentUrl);
        System.out.println("Fashion section title: " + pageTitle);

        // Assert that we navigated to fashion section
        assertTrue(currentUrl.contains("/fashion/") || 
                   currentUrl.contains("fashion") ||
                   pageTitle.contains("мод") ||
                   pageTitle.contains("fashion"),
                "Should navigate to Fashion section. Current URL: " + currentUrl);
        
        System.out.println("testNavigationToFashionSection PASSED");
    }

    /**
     * Test that articles are displayed on home page.
     */
    @Test(description = "Test that articles are displayed on home page")
    public void testArticlesAreDisplayed() {
        System.out.println("Starting testArticlesAreDisplayed...");
        
        HomePage homePage = new HomePage(driver);
        homePage.open();

        // Verify articles are present
        assertTrue(homePage.hasArticles(), "Articles should be displayed on home page");

        int articleCount = homePage.getArticlesCount();
        System.out.println("Found " + articleCount + " articles on home page");

        assertTrue(articleCount > 0, "Should have at least 1 article. Found: " + articleCount);
        
        System.out.println("testArticlesAreDisplayed PASSED");
    }
}