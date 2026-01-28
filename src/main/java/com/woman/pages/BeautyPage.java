package com.woman.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

/**
 * BeautyPage class for woman.ru Beauty section.
 * Handles navigation and interactions with the beauty section.
 */
public class BeautyPage extends BasePage {

    private static final String URL = "/beauty/";

    // Section title
    @FindBy(css = ".section-title, h1, [class*='title'], header")
    private WebElement sectionTitle;

    // Categories
    @FindBy(css = ".category-item, [class*='category']")
    private List<WebElement> categoryItems;

    // Subcategories
    @FindBy(css = ".subcategory-menu a, [class*='subcategory']")
    private List<WebElement> subcategoryLinks;

    // Articles
    @FindBy(css = ".article-list .article-item, .article-item, [class*='article'], article")
    private List<WebElement> beautyArticles;

    /**
     * Constructor for BeautyPage.
     *
     * @param driver The WebDriver instance.
     */
    public BeautyPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Opens the Beauty section page.
     */
    public void open() {
        try {
            String url = com.woman.utils.TestConfig.getBaseUrl() + URL;
            System.out.println("Opening Beauty page: " + url);
            driver.get(url);
            waitForPageLoad();
            PageFactory.initElements(driver, this);
        } catch (Exception e) {
            System.out.println("Error opening beauty page: " + e.getMessage());
            throw new RuntimeException("Failed to open beauty page", e);
        }
    }

    /**
     * Gets the section title.
     *
     * @return The section title text.
     */
    public String getSectionTitle() {
        try {
            return getText(sectionTitle);
        } catch (Exception e) {
            System.out.println("Error getting section title: " + e.getMessage());
            return "";
        }
    }

    /**
     * Checks if categories are displayed.
     *
     * @return True if categories are displayed, false otherwise.
     */
    public boolean areCategoriesDisplayed() {
        try {
            List<WebElement> categories = driver.findElements(By.cssSelector(".category-item, [class*='category']"));
            return !categories.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if subcategories are displayed.
     *
     * @return True if subcategories are displayed, false otherwise.
     */
    public boolean areSubcategoriesDisplayed() {
        try {
            List<WebElement> subcategories = driver.findElements(By.cssSelector(".subcategory-menu a, [class*='subcategory']"));
            return !subcategories.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if articles are displayed.
     *
     * @return True if articles are displayed, false otherwise.
     */
    public boolean areArticlesDisplayed() {
        try {
            List<WebElement> articles = driver.findElements(By.cssSelector(
                    ".article-list .article-item, .article-item, " +
                    ".card, .post-item, [class*='article'], article"
            ));
            return !articles.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Clicks on Face Care subcategory.
     */
    public void clickFaceCare() {
        navigateToSubcategory("Уход за лицом");
    }

    /**
     * Clicks on Body Care subcategory.
     */
    public void clickBodyCare() {
        navigateToSubcategory("Уход за телом");
    }

    /**
     * Clicks on Makeup subcategory.
     */
    public void clickMakeup() {
        navigateToSubcategory("Макияж");
    }

    /**
     * Clicks on Hairstyles subcategory.
     */
    public void clickHairstyles() {
        navigateToSubcategory("Прически");
    }

    /**
     * Helper method to navigate to subcategory.
     *
     * @param categoryName The name of the subcategory.
     */
    private void navigateToSubcategory(String categoryName) {
        try {
            WebElement categoryLink = driver.findElement(
                    By.xpath("//*[contains(text(), '" + categoryName + "')]"
            ));
            click(categoryLink);
            waitForPageLoad();
        } catch (Exception e) {
            System.out.println("Error navigating to " + categoryName + ": " + e.getMessage());
        }
    }

    /**
     * Gets the count of articles on the page.
     *
     * @return The number of articles.
     */
    public int getArticlesCount() {
        try {
            List<WebElement> articles = driver.findElements(By.cssSelector(
                    ".article-list .article-item, .article-item, " +
                    ".card, .post-item, [class*='article'], article"
            ));
            return articles.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Clicks on the first article.
     */
    public void clickFirstArticle() {
        try {
            List<WebElement> articles = driver.findElements(By.cssSelector(
                    ".article-list .article-item, .article-item, " +
                    ".card, .post-item, [class*='article'], article"
            ));
            if (!articles.isEmpty()) {
                scrollToElement(articles.get(0));
                click(articles.get(0));
                waitForPageLoad();
            }
        } catch (Exception e) {
            System.out.println("Error clicking first article: " + e.getMessage());
        }
    }
}