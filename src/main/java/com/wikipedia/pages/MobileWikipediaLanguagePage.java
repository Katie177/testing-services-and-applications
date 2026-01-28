package com.wikipedia.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Mobile language page class for Wikipedia Android app.
 * Handles interactions with language selection and settings.
 */
public class MobileWikipediaLanguagePage extends MobileBasePage {

    /**
     * Constructor for MobileWikipediaLanguagePage.
     *
     * @param driver The AndroidDriver instance.
     */
    public MobileWikipediaLanguagePage(AndroidDriver driver) {
        super(driver);
        logger("MobileWikipediaLanguagePage initialized");
    }

    /**
     * Opens the settings or preferences screen.
     * Typically done through menu navigation.
     */
    public void openSettings() {
        try {
            logger("Opening settings...");
            
            // Try to find and click settings menu item
            List<WebElement> settingsElements = driver.findElements(By.xpath(
                    "//android.widget.TextView[contains(@text, 'Settings')]"
            ));
            
            if (!settingsElements.isEmpty()) {
                settingsElements.get(0).click();
                sleep(500);
                logger("Clicked on Settings");
            } else {
                logger("Settings option not found");
            }
            
        } catch (Exception e) {
            logger("Error opening settings: " + e.getMessage());
        }
    }

    /**
     * Opens the language selection menu.
     * This is typically accessed through settings or a dedicated button.
     */
    public void openLanguageSelection() {
        try {
            logger("Opening language selection...");
            
            // Try to find language preference option
            List<WebElement> languageElements = driver.findElements(By.xpath(
                    "//android.widget.TextView[contains(@text, 'Language')] | " +
                    "//android.widget.TextView[contains(@text, 'language')]"
            ));
            
            if (!languageElements.isEmpty()) {
                languageElements.get(0).click();
                sleep(500);
                logger("Clicked on Language option");
            } else {
                logger("Language option not found");
            }
            
        } catch (Exception e) {
            logger("Error opening language selection: " + e.getMessage());
        }
    }

    /**
     * Selects a specific language from the language list.
     *
     * @param languageName The name of the language to select (e.g., "English", "Русский").
     * @return True if language was selected successfully, false otherwise.
     */
    public boolean selectLanguage(String languageName) {
        try {
            logger("Selecting language: '" + languageName + "'");
            
            // Search for the language in the list
            List<WebElement> languageOptions = driver.findElements(By.xpath(
                    "//android.widget.TextView[contains(@text, '" + languageName + "')]"
            ));
            
            if (!languageOptions.isEmpty()) {
                WebElement languageOption = languageOptions.get(0);
                logger("Found language option: '" + languageName + "'");
                languageOption.click();
                sleep(1000);
                logger("Selected language: '" + languageName + "'");
                return true;
            } else {
                logger("Language '" + languageName + "' not found in the list");
                // Try to scroll and find the language
                return scrollAndSelectLanguage(languageName);
            }
            
        } catch (Exception e) {
            logger("Error selecting language: " + e.getMessage());
            return false;
        }
    }

    /**
     * Scrolls through language list and selects a specific language.
     *
     * @param languageName The name of the language to select.
     * @return True if language was found and selected, false otherwise.
     */
    private boolean scrollAndSelectLanguage(String languageName) {
        try {
            logger("Scrolling to find language: '" + languageName + "'");
            
            int maxAttempts = 10;
            int attempts = 0;
            
            while (attempts < maxAttempts) {
                // Check if language is visible
                List<WebElement> languageOptions = driver.findElements(By.xpath(
                        "//android.widget.TextView[contains(@text, '" + languageName + "')]"
                ));
                
                if (!languageOptions.isEmpty()) {
                    languageOptions.get(0).click();
                    sleep(1000);
                    logger("Selected language: '" + languageName + "' after " + attempts + " scrolls");
                    return true;
                }
                
                swipeUp();
                attempts++;
                sleep(300);
            }
            
            logger("Language '" + languageName + "' not found after " + maxAttempts + " attempts");
            return false;
            
        } catch (Exception e) {
            logger("Error scrolling and selecting language: " + e.getMessage());
            return false;
        }
    }

    /**
     * Gets the current selected language.
     *
     * @return The name of the currently selected language.
     */
    public String getCurrentLanguage() {
        try {
            logger("Getting current language...");
            
            // Look for the currently selected language indicator
            List<WebElement> currentLanguage = driver.findElements(By.xpath(
                    "//android.widget.RadioButton[@checked='true']/following-sibling::android.widget.TextView | " +
                    "//android.widget.CheckBox[@checked='true']/following-sibling::android.widget.TextView"
            ));
            
            if (!currentLanguage.isEmpty()) {
                String language = currentLanguage.get(0).getText();
                logger("Current language: '" + language + "'");
                return language;
            }
            
            logger("Could not determine current language");
            return "";
            
        } catch (Exception e) {
            logger("Error getting current language: " + e.getMessage());
            return "";
        }
    }

    /**
     * Gets all available languages in the app.
     *
     * @return A list of available language names.
     */
    public List<String> getAvailableLanguages() {
        try {
            logger("Getting available languages...");
            
            List<WebElement> languageElements = driver.findElements(By.xpath(
                    "//android.widget.TextView[@resource-id='org.wikipedia:id/language_name']"
            ));
            
            java.util.List<String> languages = new java.util.ArrayList<>();
            for (WebElement element : languageElements) {
                String language = element.getText();
                if (!language.isEmpty()) {
                    languages.add(language);
                    logger("Available language: '" + language + "'");
                }
            }
            
            logger("Total languages available: " + languages.size());
            return languages;
            
        } catch (Exception e) {
            logger("Error getting available languages: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }

    /**
     * Checks if language selection dialog/screen is open.
     *
     * @return True if language selection is open, false otherwise.
     */
    public boolean isLanguageSelectionOpen() {
        try {
            logger("Checking if language selection is open...");
            
            List<WebElement> languageOptions = driver.findElements(By.xpath(
                    "//android.widget.TextView[@resource-id='org.wikipedia:id/language_name']"
            ));
            
            boolean isOpen = !languageOptions.isEmpty();
            logger("Language selection open: " + isOpen);
            return isOpen;
            
        } catch (Exception e) {
            logger("Error checking if language selection is open: " + e.getMessage());
            return false;
        }
    }

    /**
     * Closes the language selection dialog.
     * Typically done by clicking back or a close button.
     */
    public void closeLanguageSelection() {
        try {
            logger("Closing language selection...");
            
            // Try clicking back button (Android back key)
            driver.executeScript("mobile: keyevent", java.util.Map.of("keycode", 4));
            sleep(500);
            logger("Closed language selection");
            
        } catch (Exception e) {
            logger("Error closing language selection: " + e.getMessage());
        }
    }

    /**
     * Searches for a language in the language list by typing.
     *
     * @param languageName The language name to search for.
     */
    public void searchLanguage(String languageName) {
        try {
            logger("Searching for language: '" + languageName + "'");
            
            // Look for search field in language selection
            List<WebElement> searchFields = driver.findElements(By.xpath(
                    "//android.widget.EditText[@hint='Search']"
            ));
            
            if (!searchFields.isEmpty()) {
                WebElement searchField = searchFields.get(0);
                searchField.clear();
                searchField.sendKeys(languageName);
                sleep(500);
                logger("Searched for language: '" + languageName + "'");
            } else {
                logger("Search field not found in language selection");
            }
            
        } catch (Exception e) {
            logger("Error searching for language: " + e.getMessage());
        }
    }
}