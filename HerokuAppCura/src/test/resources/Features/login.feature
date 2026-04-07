Feature: Heroku App Login functionality

  Scenario: Check Login with valid credentials
    Given Open a browser
    Given User navigate to the Heroku Cura application
    When User enter a valid Username and Password
    When User click a login button
    Then User navigate to the Home page
