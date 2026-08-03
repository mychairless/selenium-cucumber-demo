package com.example.automation.steps;

import com.example.automation.utils.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

/**
 * Glue code for search.feature. It types a search term, submits it,
 * and checks that the results mention what we searched for.
 */
public class SearchSteps {

    @Given("the user is on the search page")
    public void the_user_is_on_the_search_page() {
        DriverManager.getDriver().get("https://duckduckgo.com/html/");
    }

    @When("the user searches for {string}")
    public void the_user_searches_for(String searchTerm) {
        WebDriver driver = DriverManager.getDriver();
        driver.findElement(By.name("q")).sendKeys(searchTerm);
        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    @Then("the search results should contain {string}")
    public void the_search_results_should_contain(String expectedText) {
        WebDriver driver = DriverManager.getDriver();

        // Wait until at least one result link is visible on the page.
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".result__a")));

        String pageText = driver.findElement(By.tagName("body")).getText().toLowerCase();
        assertTrue(
                "Expected the search results to contain: '" + expectedText + "'",
                pageText.contains(expectedText.toLowerCase())
        );
    }
}
