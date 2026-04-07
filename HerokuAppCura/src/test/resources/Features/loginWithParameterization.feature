@Smoke
Feature: Heroku App Login functionality with parameter

  Scenario Outline: Check Login with valid credentials parameter
    Given Open a browser parameter
    Given User navigate to the Heroku Cura application parameter
    When User enter a valid "<Username>" and "<Password>"
    When User click a login button parameter
    Then User navigate to the Home page parameter

    Examples:
      | Username  | Password           |
      | John Doe  | ThisIsNotAPassword |
      | John Mike | ThisIsNotAPassword |
