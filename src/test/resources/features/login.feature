Feature: User Login
  As a user of the website
  I want to log in with my credentials
  So that I can access the secure area

  # This uses the free practice site: https://the-internet.herokuapp.com/login
  # Valid credentials are:  username = tomsmith  password = SuperSecretPassword!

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
