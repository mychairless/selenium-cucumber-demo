# Selenium + Cucumber Web Automation (Login & Search)

A **beginner-friendly** UI test automation project. It opens a real Chrome
browser and automatically:

1. **Logs in** to a practice website and checks the result.
2. **Searches the web** and checks that relevant results appear.

Tests are written in **plain English** using Cucumber (BDD), and the browser is
controlled with **Selenium**. The project is built and run with **Maven**.

---

## What each tool does (in plain words)

| Tool | What it is for |
|------|----------------|
| **Java** | The programming language the automation is written in. |
| **Maven** | Downloads the libraries for you and runs the tests with one command. |
| **Selenium** | Opens and controls the web browser (clicking, typing, reading text). |
| **Cucumber** | Lets you write tests in readable English (`Given / When / Then`). |
| **JUnit** | Reports which tests passed or failed. |

> 💡 You do **not** need to download `chromedriver.exe`. Selenium 4 finds and
> downloads the correct driver automatically.

---

## Prerequisites (install these once)

You need three things installed on your machine:

1. **Java JDK 11 or newer** – check with:
   ```powershell
   java -version
   ```
2. **Apache Maven** – check with:
   ```powershell
   mvn -version
   ```
3. **Google Chrome** browser installed.

If `java` or `mvn` are "not recognized", follow the Windows 11 setup below.

---

## Setup on Windows 11 (step by step)

These steps assume a clean Windows 11 machine. Run PowerShell commands in a
**new** terminal after each install so freshly added paths are picked up.

### Option A – Fast install with winget (recommended)

Windows 11 ships with **winget** (the Windows Package Manager). Open
**PowerShell** and run:

```powershell
# 1. Install the Java JDK (Eclipse Temurin 17 LTS)
winget install --id EclipseAdoptium.Temurin.17.JDK -e

# 2. Install Apache Maven
winget install --id Apache.Maven -e

# 3. Install Google Chrome
winget install --id Google.Chrome -e
```

Close and reopen PowerShell, then jump to **Verify your setup** below.

> 💡 If `winget` is "not recognized", update **App Installer** from the
> Microsoft Store, then try again.

### Option B – Manual install (if you prefer downloading yourself)

1. **Java JDK 11+**
   - Download the Windows `.msi` installer from https://adoptium.net/
   - Run it and, on the "Custom Setup" screen, enable
     **"Set JAVA_HOME variable"** and **"Add to PATH"**.
2. **Apache Maven**
   - Download the **Binary zip** from https://maven.apache.org/download.cgi
   - Extract it to a folder such as `C:\Tools\apache-maven`.
   - Add Maven's `bin` folder to your PATH (see below).
3. **Google Chrome**
   - Download and install from https://www.google.com/chrome/

#### Setting environment variables manually (only for Option B)

If the installers did not set them for you:

1. Press **Start**, type **"Edit the system environment variables"**, open it.
2. Click **Environment Variables…**
3. Under **System variables**, click **New…** and add:
   - `JAVA_HOME` = your JDK folder, e.g. `C:\Program Files\Eclipse Adoptium\jdk-17.x.x`
4. Select the **Path** variable → **Edit** → **New**, and add:
   - `%JAVA_HOME%\bin`
   - Maven's bin folder, e.g. `C:\Tools\apache-maven\bin`
5. Click **OK** on all dialogs, then open a **new** PowerShell window.

You can also set them for the current session temporarily:

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.0"
$env:Path = "$env:JAVA_HOME\bin;C:\Tools\apache-maven\bin;$env:Path"
```

### Verify your setup

In a **new** PowerShell window, all three commands should print version info:

```powershell
java -version
mvn -version
where.exe chrome
```

If every command works without an error, you are ready to run the tests.

---

## Build the automation framework from scratch

This section creates the **entire project by hand** so you understand every
piece. By the end you will have the same working framework — no cloning
required. Run the commands in **PowerShell**.

### 1. Create the project folders

```powershell
# Pick where the project should live, then create the folder tree
cd $HOME
New-Item -ItemType Directory -Force selenium-cucumber-login-search | Out-Null
cd selenium-cucumber-login-search

# Java source packages
New-Item -ItemType Directory -Force src\test\java\com\example\automation\runners | Out-Null
New-Item -ItemType Directory -Force src\test\java\com\example\automation\steps   | Out-Null
New-Item -ItemType Directory -Force src\test\java\com\example\automation\utils   | Out-Null

# Gherkin feature files
New-Item -ItemType Directory -Force src\test\resources\features | Out-Null
```

> Maven expects this exact layout: production/test code under `src`, and the
> Java package (`com.example.automation`) mirrored as nested folders.

### 2. Create `pom.xml` (Maven config + libraries)

Create a file named `pom.xml` in the project root with this content:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.example</groupId>
    <artifactId>selenium-cucumber-login-search</artifactId>
    <version>1.0.0</version>
    <packaging>jar</packaging>

    <properties>
        <maven.compiler.source>11</maven.compiler.source>
        <maven.compiler.target>11</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <selenium.version>4.21.0</selenium.version>
        <cucumber.version>7.18.0</cucumber.version>
        <junit.version>4.13.2</junit.version>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.seleniumhq.selenium</groupId>
            <artifactId>selenium-java</artifactId>
            <version>${selenium.version}</version>
        </dependency>
        <dependency>
            <groupId>io.cucumber</groupId>
            <artifactId>cucumber-java</artifactId>
            <version>${cucumber.version}</version>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>io.cucumber</groupId>
            <artifactId>cucumber-junit</artifactId>
            <version>${cucumber.version}</version>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>junit</groupId>
            <artifactId>junit</artifactId>
            <version>${junit.version}</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-surefire-plugin</artifactId>
                <version>3.2.5</version>
                <configuration>
                    <includes>
                        <include>**/TestRunner.java</include>
                    </includes>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

### 3. Create the browser helper — `DriverManager.java`

Path: `src/test/java/com/example/automation/utils/DriverManager.java`

```java
package com.example.automation.utils;

import org.openqa.selenium.WebDriver;

/**
 * Holds the WebDriver so Hooks can create it and every step class can reuse
 * the SAME browser window. ThreadLocal keeps it safe for parallel runs.
 */
public class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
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
```

### 4. Create the setup/teardown — `Hooks.java`

Path: `src/test/java/com/example/automation/steps/Hooks.java`

```java
package com.example.automation.steps;

import com.example.automation.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/**
 * Runs automatically BEFORE and AFTER every scenario: opens a fresh Chrome
 * before each test and closes it afterwards.
 */
public class Hooks {

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        // Remove the "//" below to run without a visible window (headless).
        // options.addArguments("--headless=new");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        DriverManager.setDriver(driver);
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
```

### 5. Create the step definitions

**`LoginSteps.java`** — path:
`src/test/java/com/example/automation/steps/LoginSteps.java`

```java
package com.example.automation.steps;

import com.example.automation.utils.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertTrue;

/** Connects each line in login.feature to real Selenium actions. */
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
```

**`SearchSteps.java`** — path:
`src/test/java/com/example/automation/steps/SearchSteps.java`

```java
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

/** Glue code for search.feature. */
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

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".result__a")));

        String pageText = driver.findElement(By.tagName("body")).getText().toLowerCase();
        assertTrue(
                "Expected the search results to contain: '" + expectedText + "'",
                pageText.contains(expectedText.toLowerCase())
        );
    }
}
```

### 6. Create the test runner — `TestRunner.java`

Path: `src/test/java/com/example/automation/runners/TestRunner.java`

```java
package com.example.automation.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Ties everything together: where the feature files are (features), where the
 * step code is (glue), and what reports to produce (plugin). Run: mvn test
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
    // The annotations do all the work.
}
```

### 7. Create the feature files (plain-English tests)

**`login.feature`** — path:
`src/test/resources/features/login.feature`

```gherkin
Feature: User Login
  As a user of the website
  I want to log in with my credentials
  So that I can access the secure area

  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user enters username "tomsmith" and password "SuperSecretPassword!"
    And the user clicks the login button
    Then the user should see the message "You logged into a secure area!"

  Scenario: Unsuccessful login with invalid credentials
    Given the user is on the login page
    When the user enters username "wronguser" and password "wrongpass"
    And the user clicks the login button
    Then the user should see the message "Your username is invalid!"
```

**`search.feature`** — path:
`src/test/resources/features/search.feature`

```gherkin
Feature: Web Search
  As a user
  I want to search the web for a topic
  So that I can find relevant results

  Scenario: Search returns relevant results
    Given the user is on the search page
    When the user searches for "Selenium WebDriver"
    Then the search results should contain "Selenium"
```

### 8. Download the libraries and run

Maven reads `pom.xml` and downloads Selenium, Cucumber, and JUnit for you:

```powershell
# Download all dependencies (cached in %USERPROFILE%\.m2 for next time)
mvn clean install -DskipTests

# Run the whole suite
mvn test
```

Chrome should open, run the login and search scenarios, then close. You do
**not** need to download `chromedriver.exe` — Selenium 4's built-in
**Selenium Manager** fetches the matching driver automatically.

> 🏢 **Behind a corporate proxy/firewall?** Maven and Selenium Manager both
> need internet access. If downloads fail, set a proxy for the session:
> ```powershell
> $env:HTTPS_PROXY = "http://user:pass@proxy-host:port"
> ```
> or add a `<proxy>` block to `%USERPROFILE%\.m2\settings.xml`.

---

## Project structure

```
selenium-cucumber-login-search/
├── pom.xml                          # Maven config + list of libraries
├── README.md                        # This file
└── src/
    └── test/
        ├── java/
        │   └── com/example/automation/
        │       ├── runners/
        │       │   └── TestRunner.java      # Starts the tests
        │       ├── steps/
        │       │   ├── Hooks.java           # Opens/closes the browser
        │       │   ├── LoginSteps.java      # Code behind login steps
        │       │   └── SearchSteps.java     # Code behind search steps
        │       └── utils/
        │           └── DriverManager.java   # Shares the browser between steps
        └── resources/
            └── features/
                ├── login.feature            # Login test in English
                └── search.feature           # Search test in English
```

### How the pieces connect

```
login.feature  ──►  LoginSteps.java  ──►  Selenium controls Chrome
   (English)          (Java code)              (real browser)
```

A line like `When the user enters username "tomsmith" ...` in the `.feature`
file is matched to a Java method in a `Steps` class that actually types into
the browser.

---

## How to run the tests

Open a terminal **inside the project folder** and run:

```powershell
mvn test
```

The first run downloads the libraries (this can take a minute). Then Chrome
will open, perform the login and search, and close automatically.

### Run only one feature

```powershell
# Only the login tests
mvn test "-Dcucumber.filter.tags=@login"
```
> To use tags, add a line like `@login` above `Scenario:` in the feature file.

---

## What you should see

- A Chrome window opens and closes for each scenario.
- In the terminal, a summary like:
  ```
  3 Scenarios (3 passed)
  ...
  BUILD SUCCESS
  ```
- An HTML report is created at:
  ```
  target/cucumber-report.html
  ```
  Open it in a browser to see a nice pass/fail report.

---

## The test sites used

| Test | Website | Login details |
|------|---------|---------------|
| Login | https://the-internet.herokuapp.com/login | user: `tomsmith` / pass: `SuperSecretPassword!` |
| Search | https://duckduckgo.com/html/ | none needed |

These are free, public sites made for practicing automation.

---

## Try changing something (great for learning)

1. **Change the search term** in
   [src/test/resources/features/search.feature](src/test/resources/features/search.feature)
   from `"Selenium WebDriver"` to something else and re-run `mvn test`.
2. **Run without a visible browser (headless):** open
   [src/test/java/com/example/automation/steps/Hooks.java](src/test/java/com/example/automation/steps/Hooks.java)
   and remove the `//` in front of:
   ```java
   // options.addArguments("--headless=new");
   ```

---

## Troubleshooting

| Problem | Fix |
|---------|-----|
| `java`/`mvn` not recognized | Install Java JDK and Maven, then reopen the terminal. |
| Chrome opens then closes instantly with an error | Make sure Google Chrome is installed and up to date. |
| Tests are slow on first run | Normal – Maven is downloading libraries once. |
| Search test fails randomly | The search site may be busy; just run `mvn test` again. |
| Behind a corporate proxy/firewall | Selenium may be unable to download the driver; ask IT for proxy settings or set `HTTPS_PROXY`. |

---

## Next steps to grow this project

- Add a new `Scenario` to a feature file and its matching step method.
- Introduce the **Page Object Model** (put page selectors in their own classes).
- Add more browsers (Firefox, Edge).
- Run tests automatically with GitHub Actions or another CI tool.

Happy testing! 🎉
