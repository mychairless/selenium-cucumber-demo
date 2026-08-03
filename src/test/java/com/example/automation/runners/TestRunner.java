package com.example.automation.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * This class ties everything together and tells Cucumber:
 *   - where the .feature files are  (features)
 *   - where the step definition code is  (glue)
 *   - what reports to produce  (plugin)
 *
 * Run all tests with:  mvn test
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.example.automation.steps",
        plugin = {
                "pretty",
                "html:target/cucumber-report.html"
        },
        monochrome = true
)
public class TestRunner {
    // No code needed here - the annotations do all the work.
}
