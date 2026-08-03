package com.example.automation.utils;

import org.openqa.selenium.WebDriver;

/**
 * Holds the WebDriver (the browser) so that the Hooks class can create it
 * and every step definition class can use the SAME browser window.
 *
 * ThreadLocal makes this safe if you ever run tests in parallel.
 */
public class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
        // utility class - no instances needed
    }

    public static void setDriver(WebDriver driver) {
        DRIVER.set(driver);
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        if (DRIVER.get() != null) {
            DRIVER.get().quit();
            DRIVER.remove();
        }
    }
}
