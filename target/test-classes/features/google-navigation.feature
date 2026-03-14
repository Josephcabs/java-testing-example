Feature: Google navigation

  Scenario: Open Google home page
    Given the browser is ready
    When the user opens Google
    Then the page title should contain Google
