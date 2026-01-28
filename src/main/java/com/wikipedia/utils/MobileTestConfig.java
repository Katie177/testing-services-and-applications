package com.wikipedia.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Mobile test configuration class for Appium.
 * Loads properties from mobile.properties file for Android device setup.
 */
public class MobileTestConfig {
    private static final Properties properties = new Properties();
    
    // Default values for Appium
    private static final String DEFAULT_APPIUM_SERVER_URL = "http://127.0.0.1:4723";
    private static final String DEFAULT_PLATFORM_NAME = "Android";
    private static final String DEFAULT_PLATFORM_VERSION = "14";
    private static final String DEFAULT_DEVICE_NAME = "emulator-5554";
    private static final String DEFAULT_APP_PACKAGE = "org.wikipedia";
    private static final String DEFAULT_APP_ACTIVITY = "org.wikipedia.main.MainActivity";
    private static final String DEFAULT_APP_PATH = "/path/to/Wikipedia.apk";
    private static final int DEFAULT_TIMEOUT = 30;

    static {
        try (InputStream input = MobileTestConfig.class.getClassLoader()
                .getResourceAsStream("mobile.properties")) {
            if (input != null) {
                properties.load(input);
                System.out.println("Mobile properties loaded successfully");
                System.out.println("Appium Server URL: " + properties.getProperty("appium.server.url"));
                System.out.println("Platform: " + properties.getProperty("platform.name"));
                System.out.println("Device Name: " + properties.getProperty("device.name"));
            } else {
                System.out.println("mobile.properties file not found, using defaults");
            }
        } catch (IOException e) {
            System.out.println("Error loading mobile properties: " + e.getMessage());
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
     * Gets the Appium server URL.
     *
     * @return The Appium server URL.
     */
    public static String getAppiumServerUrl() {
        String url = getProperty("appium.server.url");
        return url != null ? url : DEFAULT_APPIUM_SERVER_URL;
    }

    /**
     * Gets the platform name.
     *
     * @return The platform name (e.g., "Android").
     */
    public static String getPlatformName() {
        String platform = getProperty("platform.name");
        return platform != null ? platform : DEFAULT_PLATFORM_NAME;
    }

    /**
     * Gets the platform version.
     *
     * @return The platform version (e.g., "14").
     */
    public static String getPlatformVersion() {
        String version = getProperty("platform.version");
        return version != null ? version : DEFAULT_PLATFORM_VERSION;
    }

    /**
     * Gets the device name.
     *
     * @return The device name.
     */
    public static String getDeviceName() {
        String device = getProperty("device.name");
        return device != null ? device : DEFAULT_DEVICE_NAME;
    }

    /**
     * Gets the application package name.
     *
     * @return The app package name.
     */
    public static String getAppPackage() {
        String appPackage = getProperty("app.package");
        return appPackage != null ? appPackage : DEFAULT_APP_PACKAGE;
    }

    /**
     * Gets the application activity name.
     *
     * @return The app activity name.
     */
    public static String getAppActivity() {
        String appActivity = getProperty("app.activity");
        return appActivity != null ? appActivity : DEFAULT_APP_ACTIVITY;
    }

    /**
     * Gets the application APK path.
     *
     * @return The app APK path.
     */
    public static String getAppPath() {
        String appPath = getProperty("app.path");
        return appPath != null ? appPath : DEFAULT_APP_PATH;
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

    /**
     * Gets the implicit wait timeout in seconds.
     *
     * @return The implicit wait timeout.
     */
    public static int getImplicitWaitTimeout() {
        String timeoutStr = getProperty("implicit.wait.timeout");
        if (timeoutStr != null && !timeoutStr.isEmpty()) {
            try {
                return Integer.parseInt(timeoutStr);
            } catch (NumberFormatException e) {
                return 10;
            }
        }
        return 10;
    }
}