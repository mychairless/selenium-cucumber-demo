Feature: Web Search
  As a user
  I want to search the web for a topic
  So that I can find relevant results

  # This uses the lightweight, automation-friendly DuckDuckGo HTML page:
  # https://duckduckgo.com/html/

  Scenario: Search returns relevant results
    Given the user is on the search page
    When the user searches for "Selenium WebDriver"
    Then the search results should contain "Selenium"
