package com.woman.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

/**
 * ArticlePage class for woman.ru website.
 * Handles interactions with article pages.
 */
public class ArticlePage extends BasePage {

    // Article title
    @FindBy(css = ".article-title, h1, [class*='title']")
    private WebElement articleTitle;

    // Article content
    @FindBy(css = ".article-content, [class*='content'], article")
    private WebElement articleContent;

    // Article author
    @FindBy(css = ".article-author, [class*='author']")
    private WebElement articleAuthor;

    // Article date
    @FindBy(css = ".article-date, [class*='date'], time")
    private WebElement articleDate;

    // Comments section
    @FindBy(css = ".comments-section, [class*='comments']")
    private WebElement commentsSection;

    // Similar articles
    @FindBy(css = ".similar-articles, [class*='similar']")
    private WebElement similarArticles;

    // Social share buttons
    @FindBy(css = ".social-share, [class*='social'], [class*='share']")
    private WebElement socialShare;

    /**
     * Constructor for ArticlePage.
     *
     * @param driver The WebDriver instance.
     */
    public ArticlePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Gets the article title.
     *
     * @return The article title text.
     */
    public String getArticleTitle() {
        try {
            return getText(articleTitle);
        } catch (Exception e) {
            System.out.println("Error getting article title: " + e.getMessage());
            return "";
        }
    }

    /**
     * Checks if article content is displayed.
     *
     * @return True if article content is displayed, false otherwise.
     */
    public boolean isArticleContentDisplayed() {
        try {
            // Try multiple selectors for article content
            List<WebElement> contentElements = driver.findElements(By.xpath(
                    "//*[@class[contains(., 'article-content')] or @class[contains(., 'content')] or " +
                    "name()='article' or @class[contains(., 'body')]]"
            ));
            return !contentElements.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if author information is displayed.
     *
     * @return True if author is displayed, false otherwise.
     */
    public boolean isAuthorDisplayed() {
        try {
            // Try multiple selectors for author
            List<WebElement> authorElements = driver.findElements(By.xpath(
                    "//*[@class[contains(., 'author')] or @class[contains(., 'author-name')] or " +
                    "@class[contains(., 'byline')]]"
            ));
            return !authorElements.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if article date is displayed.
     *
     * @return True if date is displayed, false otherwise.
     */
    public boolean isDateDisplayed() {
        try {
            // Try multiple selectors for date
            List<WebElement> dateElements = driver.findElements(By.xpath(
                    "//time | //*[@class[contains(., 'date')] or @class[contains(., 'published')] or " +
                    "@class[contains(., 'timestamp')]]"
            ));
            return !dateElements.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if comments section is displayed.
     *
     * @return True if comments section is displayed, false otherwise.
     */
    public boolean isCommentsSectionDisplayed() {
        try {
            List<WebElement> commentElements = driver.findElements(By.xpath(
                    "//*[@class[contains(., 'comments')] or @class[contains(., 'comment')] or " +
                    "@class[contains(., 'discussion')]]"
            ));
            return !commentElements.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if similar articles section is displayed.
     *
     * @return True if similar articles are displayed, false otherwise.
     */
    public boolean areSimilarArticlesDisplayed() {
        try {
            List<WebElement> similarElements = driver.findElements(By.xpath(
                    "//*[@class[contains(., 'similar')] or @class[contains(., 'related')] or " +
                    "@class[contains(., 'recommendations')]]"
            ));
            return !similarElements.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if social share buttons are displayed.
     *
     * @return True if social share buttons are displayed, false otherwise.
     */
    public boolean areSocialShareButtonsDisplayed() {
        try {
            List<WebElement> shareElements = driver.findElements(By.xpath(
                    "//*[@class[contains(., 'social')] or @class[contains(., 'share')] or " +
                    "@class[contains(., 'sharing')]]"
            ));
            return !shareElements.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the current page URL.
     *
     * @return The current page URL.
     */
    public String getPageUrl() {
        return driver.getCurrentUrl();
    }
}