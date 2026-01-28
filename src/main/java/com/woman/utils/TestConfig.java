package com.woman.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Test configuration class that loads properties from test.properties file.
 * Provides static methods to access configuration values.
 */
public class TestConfig {
    private static final Properties properties = new Properties();
    private static final String DEFAULT_BASE_URL = "https://www.woman.ru/";
    private static final String DEFAULT_BROWSER = "chrome";
    private static final int DEFAULT_TIMEOUT = 30;

    static {
        try (InputStream input = TestConfig.class.getClassLoader()
                .getResourceAsStream("test.properties")) {
            if (input != null) {
                properties.load(input);
                System.out.println("Properties loaded successfully");
                System.out.println("Base URL: " + properties.getProperty("base.url"));
                System.out.println("Browser: " + properties.getProperty("browser"));
                System.out.println("Timeout: " + properties.getProperty("timeout"));
            } else {
                System.out.println("test.properties file not found, using defaults");
            }
        } catch (IOException e) {
            System.out.println("Error loading properties: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Gets a property value by key.
     *
     * @param key The property key.
     * @return The property value, or null if not found.
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Gets the base URL for testing.
     *
     * @return The base URL.
     */
    public static String getBaseUrl() {
        String url = getProperty("base.url");
        return url != null ? url : DEFAULT_BASE_URL;
    }

    /**
     * Gets the browser type to use for testing.
     *
     * @return The browser type (e.g., "chrome").
     */
    public static String getBrowser() {
        String browser = getProperty("browser");
        return browser != null ? browser : DEFAULT_BROWSER;
    }

    /**
     * Gets the timeout value in seconds.
     *
     * @return The timeout value.
     */
    public static int getTimeout() {
        String timeoutStr = getProperty("timeout");
        if (timeoutStr != null && !timeoutStr.isEmpty()) {
            try {
                return Integer.parseInt(timeoutStr);
            } catch (NumberFormatException e) {
                System.out.println("Invalid timeout value: " + timeoutStr + ", using default");
                return DEFAULT_TIMEOUT;
            }
        }
        return DEFAULT_TIMEOUT;
    }
}