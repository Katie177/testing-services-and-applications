package com.woman.tests;

import com.woman.pages.HomePage;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Form and input tests for woman.ru website.
 * Tests search queries, page responsiveness, and URL patterns.
 */
public class FormTests extends BaseTest {

    /**
     * Test different search queries.
     */
    @Test(description = "Test search functionality with different queries")
    public void testDifferentSearchQueries() {
        System.out.println("Starting testDifferentSearchQueries...");
        
        // Test queries
        String[] testQueries = {
                "диета",
                "упражнения",
                "любовь",
                "ребенок",
                "мода"
        };

        for (String query : testQueries) {
            System.out.println("\nTesting search query: " + query);
            
            HomePage homePage = new HomePage(driver);
            homePage.open();
            sleep(150);

            homePage.search(query);
            sleep(300);

            String currentUrl = driver.getCurrentUrl().toLowerCase();
            String pageTitle = driver.getTitle().toLowerCase();

            System.out.println("URL: " + currentUrl);
            System.out.println("Title: " + pageTitle);

            // Verify search was performed
            assertTrue(currentUrl.contains("search") || currentUrl.contains("q="),
                    "Should navigate to search page for query: " + query + " URL: " + currentUrl);
            
            // Verify we're on woman.ru domain
            assertTrue(currentUrl.contains("woman.ru"),
                    "Should stay on woman.ru domain. URL: " + currentUrl);
        }
        
        System.out.println("\ntestDifferentSearchQueries PASSED");
    }

    /**
     * Test page responsiveness and element visibility.
     */
    @Test(description = "Test page responsiveness and element visibility")
    public void testPageResponsiveness() {
        System.out.println("Starting testPageResponsiveness...");
        
        HomePage homePage = new HomePage(driver);
        homePage.open();

        sleep(300);

        // Verify main elements are displayed
        assertTrue(homePage.isHeaderDisplayed(), "Header should be responsive");
        assertTrue(homePage.isNavigationDisplayed(), "Navigation should be responsive");
        assertTrue(homePage.isFooterDisplayed(), "Footer should be responsive");

        // Verify content is loaded
        assertTrue(homePage.hasArticles(), "Content should be loaded");
        
        int articlesCount = homePage.getArticlesCount();
        System.out.println("Articles count: " + articlesCount);
        assertTrue(articlesCount > 0, "Should have articles. Count: " + articlesCount);

        // Verify URL is valid
        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.startsWith("https://"), "Should use HTTPS. URL: " + currentUrl);
        assertTrue(currentUrl.contains("woman.ru"), "Should be correct domain. URL: " + currentUrl);

        // Verify page title
        String pageTitle = driver.getTitle();
        assertFalse(pageTitle.isEmpty(), "Page title should not be empty");
        assertTrue(pageTitle.length() > 5, "Page title should be meaningful. Title: " + pageTitle);

        System.out.println("\nPage is responsive:");
        System.out.println("URL: " + currentUrl);
        System.out.println("Title: " + pageTitle);
        System.out.println("Has articles: " + homePage.hasArticles());
        System.out.println("\ntestPageResponsiveness PASSED");
    }

    /**
     * Test URL patterns for different sections.
     */
    @Test(description = "Test URL patterns for different sections")
    public void testURLPatterns() {
        System.out.println("Starting testURLPatterns...");
        
        // Test cases with section names and expected URL patterns
        String[][] testCases = {
                {"beauty", "/beauty/"},
                {"fashion", "/fashion/"},
                {"health", "/health/"},
                {"relations", "/relations/"},
                {"kids", "/kids/"},
                {"stars", "/stars/"}
        };

        for (String[] testCase : testCases) {
            String sectionName = testCase[0];
            String expectedPath = testCase[1];

            System.out.println("\nTesting section: " + sectionName);
            
            HomePage homePage = new HomePage(driver);
            homePage.open();
            sleep(150);

            // Navigate to section based on name
            switch (sectionName) {
                case "beauty":
                    homePage.goToBeauty();
                    break;
                case "fashion":
                    homePage.goToFashion();
                    break;
                case "health":
                    homePage.goToHealth();
                    break;
                case "relations":
                    homePage.goToRelations();
                    break;
                case "kids":
                    homePage.goToKids();
                    break;
                case "stars":
                    homePage.goToStars();
                    break;
            }

            sleep(200);

            String currentUrl = driver.getCurrentUrl();
            String pageTitle = driver.getTitle().toLowerCase();
            
            System.out.println("Actual URL: " + currentUrl);
            System.out.println("Page title: " + pageTitle);

            // Verify URL matches expected pattern
            boolean urlMatches = currentUrl.contains(expectedPath) ||
                    currentUrl.contains(sectionName) ||
                    pageTitle.contains(sectionName);

            assertTrue(urlMatches,
                    "URL should match pattern for section: " + sectionName + ". URL: " + currentUrl);
            
            // Verify we're on woman.ru domain
            assertTrue(currentUrl.contains("woman.ru"),
                    "Should be on woman.ru domain. URL: " + currentUrl);
        }
        
        System.out.println("\ntestURLPatterns PASSED");
    }
}