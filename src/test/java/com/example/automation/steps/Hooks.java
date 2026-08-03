package com.example.automation.steps;

import com.example.automation.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/**
 * Hooks run automatically BEFORE and AFTER every scenario.
 * Here we open a fresh browser before each test and close it afterwards.
 */
public class Hooks {

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        // Tip: remove the "//" on the next line to run without a visible
        // browser window (headless mode) - useful on build servers.
        // options.addArguments("--headless=new");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        // Wait up to 10s for elements to appear before failing.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        DriverManager.setDriver(driver);
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
