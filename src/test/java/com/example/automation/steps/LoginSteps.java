package com.example.automation.steps;

import com.example.automation.utils.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertTrue;

/**
 * These methods are the "glue" that connect each plain-English line in
 * login.feature to real Selenium browser actions.
 */
public class LoginSteps {

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        DriverManager.getDriver().get("https://the-internet.herokuapp.com/login");
    }

    @When("the user enters username {string} and password {string}")
    public void the_user_enters_username_and_password(String username, String password) {
        WebDriver driver = DriverManager.getDriver();
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @And("the user clicks the login button")
    public void the_user_clicks_the_login_button() {
        DriverManager.getDriver().findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Then("the user should see the message {string}")
    public void the_user_should_see_the_message(String expectedMessage) {
        String actualMessage = DriverManager.getDriver().findElement(By.id("flash")).getText();
        assertTrue(
                "Expected the page to contain: '" + expectedMessage + "' but got: '" + actualMessage + "'",
                actualMessage.contains(expectedMessage)
        );
    }
}
