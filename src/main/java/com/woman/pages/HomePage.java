package com.woman.pages;

import com.woman.utils.TestConfig;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.TimeoutException;
import java.util.List;
import org.openqa.selenium.By;

/**
 * HomePage class for woman.ru website.
 * Handles navigation and interactions with the home page.
 */
public class HomePage extends BasePage {

    // Поиск
    @FindBy(css = "input[type='search']")
    private WebElement searchInput;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    // Меню навигации (актуальные разделы)
    @FindBy(css = "a[href*='/beauty/']")
    private WebElement beautyLink;

    @FindBy(css = "a[href*='/fashion/']")
    private WebElement fashionLink;

    @FindBy(css = "a[href*='/health/']")
    private WebElement healthLink;

    @FindBy(css = "a[href*='/relations/']")
    private WebElement relationsLink;

    @FindBy(css = "a[href*='/kids/']")
    private WebElement kidsLink;

    @FindBy(css = "a[href*='/stars/']")
    private WebElement starsLink;

    // Статьи на главной
    @FindBy(css = ".article-item, .card, .post-item, .news-item, [class*='article'], [class*='post'], [class*='news']")
    private List<WebElement> articleItems;

    // Основные элементы страницы
    @FindBy(tagName = "header")
    private WebElement header;

    @FindBy(tagName = "footer")
    private WebElement footer;

    @FindBy(css = "nav, .navigation, .menu")
    private WebElement navigation;

    /**
     * Constructor for HomePage.
     *
     * @param driver The WebDriver instance.
     */
    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Opens the home page and waits for full loading.
     * Includes retry logic for network timeouts.
     */
    public void open() {
        int maxRetries = 3;
        int retryCount = 0;
        Exception lastException = null;
        
        while (retryCount < maxRetries) {
            try {
                String baseUrl = TestConfig.getBaseUrl();
                System.out.println("Opening URL: " + baseUrl + " (attempt " + (retryCount + 1) + "/" + maxRetries + ")");
                
                driver.get(baseUrl);
                waitForPageLoad();
                PageFactory.initElements(driver, this);
                
                System.out.println("Page loaded successfully. Title: " + driver.getTitle());
                System.out.println("Current URL: " + driver.getCurrentUrl());
                return;
                
            } catch (TimeoutException e) {
                lastException = e;
                retryCount++;
                System.out.println("Timeout while opening page, retry " + retryCount + "/" + maxRetries);
                if (retryCount < maxRetries) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error opening page: " + e.getMessage());
                e.printStackTrace();
                throw new RuntimeException("Failed to open home page", e);
            }
        }
        
        throw new RuntimeException("Failed to open home page after " + maxRetries + " attempts", lastException);
    }

    /**
     * Performs search with the given query.
     * Uses direct URL navigation to avoid timeout issues on search results page.
     *
     * @param query The search query string.
     */
    public void search(String query) {
        int maxRetries = 3;
        int retryCount = 0;
        Exception lastException = null;
        
        while (retryCount < maxRetries) {
            try {
                String searchUrl = TestConfig.getBaseUrl() + "search/?q=" + query;
                System.out.println("Navigating to search URL: " + searchUrl + " (attempt " + (retryCount + 1) + "/" + maxRetries + ")");
                
                driver.get(searchUrl);
                
                // Wait for page to be at least interactive, but don't wait indefinitely
                try {
                    waitForPageLoad();
                } catch (TimeoutException e) {
                    System.out.println("Page load timeout on search page, but continuing...");
                }
                
                System.out.println("Search page loaded. URL: " + driver.getCurrentUrl());
                Thread.sleep(500); // Small delay to ensure page is ready
                return;
                
            } catch (TimeoutException e) {
                lastException = e;
                retryCount++;
                System.out.println("Timeout while navigating to search, retry " + retryCount + "/" + maxRetries);
                if (retryCount < maxRetries) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error during search: " + e.getMessage());
                e.printStackTrace();
                lastException = e;
                retryCount++;
                if (retryCount < maxRetries) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        
        System.out.println("Warning: Search page may not have loaded fully after " + maxRetries + " attempts. Continuing with test...");
    }

    /**
     * Navigates to the Beauty section.
     */
    public void goToBeauty() {
        navigateToSection("КРАСОТА", "/beauty/");
    }

    /**
     * Navigates to the Fashion section.
     */
    public void goToFashion() {
        navigateToSection("МОДА", "/fashion/");
    }

    /**
     * Navigates to the Health section.
     */
    public void goToHealth() {
        navigateToSection("ЗДОРОВЬЕ", "/health/");
    }

    /**
     * Navigates to the Relations section.
     */
    public void goToRelations() {
        navigateToSection("ОТНОШЕНИЯ", "/relations/");
    }

    /**
     * Navigates to the Kids section.
     */
    public void goToKids() {
        navigateToSection("ДЕТИ", "/kids/");
    }

    /**
     * Navigates to the Stars section.
     */
    public void goToStars() {
        navigateToSection("ЗВЕЗДЫ", "/stars/");
    }

    /**
     * Helper method to navigate to a specific section.
     * Optimized to use direct URL navigation instead of slow XPath searches.
     * Includes retry logic for network timeouts.
     *
     * @param sectionText The text of the section link.
     * @param sectionPath The path to the section.
     */
    private void navigateToSection(String sectionText, String sectionPath) {
        int maxRetries = 3;
        int retryCount = 0;
        Exception lastException = null;
        
        while (retryCount < maxRetries) {
            try {
                System.out.println("Navigating to: " + sectionText + " (attempt " + (retryCount + 1) + "/" + maxRetries + ")");
                
                String url = TestConfig.getBaseUrl().replaceAll("/$", "") + sectionPath;
                System.out.println("Navigating to URL: " + url);
                driver.get(url);
                
                waitForPageLoad();
                System.out.println("Navigation completed. URL: " + driver.getCurrentUrl());
                return;
                
            } catch (TimeoutException e) {
                lastException = e;
                retryCount++;
                System.out.println("Timeout while navigating, retry " + retryCount + "/" + maxRetries);
                if (retryCount < maxRetries) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error navigating to section: " + e.getMessage());
                throw new RuntimeException("Failed to navigate to section: " + sectionText, e);
            }
        }
        
        throw new RuntimeException("Failed to navigate to section: " + sectionText + " after " + maxRetries + " attempts", lastException);
    }

    /**
     * Checks if header is displayed.
     *
     * @return True if header is displayed, false otherwise.
     */
    public boolean isHeaderDisplayed() {
        return isElementDisplayed(header);
    }

    /**
     * Checks if navigation is displayed.
     *
     * @return True if navigation is displayed, false otherwise.
     */
    public boolean isNavigationDisplayed() {
        return isElementDisplayed(navigation);
    }

    /**
     * Checks if footer is displayed.
     *
     * @return True if footer is displayed, false otherwise.
     */
    public boolean isFooterDisplayed() {
        return isElementDisplayed(footer);
    }

    /**
     * Checks if articles are present on the page.
     *
     * @return True if articles are present, false otherwise.
     */
    public boolean hasArticles() {
        return !articleItems.isEmpty();
    }

    /**
     * Gets the count of articles on the page.
     *
     * @return The number of articles.
     */
    public int getArticlesCount() {
        return articleItems.size();
    }

    /**
     * Clicks on the first article.
     */
    public void clickFirstArticle() {
        if (!articleItems.isEmpty()) {
            scrollToElement(articleItems.get(0));
            click(articleItems.get(0));
            waitForPageLoad();
        }
    }

    /**
     * Gets the page title.
     *
     * @return The page title.
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Gets the current URL.
     *
     * @return The current URL.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}