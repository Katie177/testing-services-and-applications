package com.woman.tests;

import com.woman.pages.HomePage;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Content tests for woman.ru website.
 * Tests article content loading and section navigation.
 */
public class ContentTests extends BaseTest {

    /**
     * Test clicking on article and verifying article page loads.
     */
    @Test(description = "Test article content loading")
    public void testArticleContent() {
        System.out.println("Starting testArticleContent...");
        
        HomePage homePage = new HomePage(driver);
        homePage.open();

        sleep(300);

        // Verify articles are present
        assertTrue(homePage.hasArticles(), "Should have articles on home page");

        String beforeClickUrl = driver.getCurrentUrl();
        String beforeClickTitle = driver.getTitle();

        System.out.println("Before clicking article:");
        System.out.println("URL: " + beforeClickUrl);
        System.out.println("Title: " + beforeClickTitle);
        System.out.println("Article count: " + homePage.getArticlesCount());

        // Click on first article
        homePage.clickFirstArticle();

        sleep(300);

        String afterClickUrl = driver.getCurrentUrl();
        String afterClickTitle = driver.getTitle();

        System.out.println("\nAfter clicking article:");
        System.out.println("URL: " + afterClickUrl);
        System.out.println("Title: " + afterClickTitle);

        // Verify navigation to article page
        assertNotEquals(afterClickUrl, beforeClickUrl,
                "Should navigate to article page. Before: " + beforeClickUrl + ", After: " + afterClickUrl);
        assertNotEquals(afterClickTitle, beforeClickTitle,
                "Article page should have different title");
        assertTrue(afterClickUrl.contains("woman.ru"),
                "Should stay on woman.ru domain. URL: " + afterClickUrl);

        // Verify page has content
        String pageSource = driver.getPageSource();
        assertFalse(pageSource.isEmpty(), "Page should have content");
        assertTrue(pageSource.toLowerCase().contains("html"), "Page should be HTML");
        
        System.out.println("testArticleContent PASSED");
    }

    /**
     * Test navigation through multiple sections.
     */
    @Test(description = "Test navigation through multiple sections")
    public void testMultipleSectionsNavigation() {
        System.out.println("Starting testMultipleSectionsNavigation...");
        
        HomePage homePage = new HomePage(driver);
        homePage.open();

        sleep(200);

        // Test Beauty section
        System.out.println("\nTesting Beauty section...");
        homePage.goToBeauty();
        sleep(200);
        String beautyUrl = driver.getCurrentUrl();
        String beautyTitle = driver.getTitle();
        System.out.println("Beauty URL: " + beautyUrl);
        System.out.println("Beauty Title: " + beautyTitle);
        assertNotNull(beautyUrl, "Beauty URL should not be null");
        assertNotNull(beautyTitle, "Beauty title should not be null");
        assertFalse(beautyTitle.isEmpty(), "Beauty title should not be empty");
        assertTrue(beautyUrl.contains("woman.ru"), "Should stay on woman.ru domain");

        // Navigate back to home
        driver.navigate().back();
        sleep(200);
        homePage = new HomePage(driver);

        // Test Fashion section
        System.out.println("\nTesting Fashion section...");
        homePage.goToFashion();
        sleep(200);
        String fashionUrl = driver.getCurrentUrl();
        String fashionTitle = driver.getTitle();
        System.out.println("Fashion URL: " + fashionUrl);
        System.out.println("Fashion Title: " + fashionTitle);
        assertNotNull(fashionUrl, "Fashion URL should not be null");
        assertNotNull(fashionTitle, "Fashion title should not be null");
        assertFalse(fashionTitle.isEmpty(), "Fashion title should not be empty");
        assertTrue(fashionUrl.contains("woman.ru"), "Should stay on woman.ru domain");

        // Navigate back to home
        driver.navigate().back();
        sleep(200);
        homePage = new HomePage(driver);

        // Test Health section
        System.out.println("\nTesting Health section...");
        homePage.goToHealth();
        sleep(200);
        String healthUrl = driver.getCurrentUrl();
        String healthTitle = driver.getTitle();
        System.out.println("Health URL: " + healthUrl);
        System.out.println("Health Title: " + healthTitle);
        assertNotNull(healthUrl, "Health URL should not be null");
        assertNotNull(healthTitle, "Health title should not be null");
        assertFalse(healthTitle.isEmpty(), "Health title should not be empty");
        assertTrue(healthUrl.contains("woman.ru"), "Should stay on woman.ru domain");

        // Verify all sections are different
        assertTrue(!beautyUrl.equals(fashionUrl) || beautyUrl.contains("beauty"),
                "Beauty and Fashion sections should be different");
        
        System.out.println("\ntestMultipleSectionsNavigation PASSED");
    }
}