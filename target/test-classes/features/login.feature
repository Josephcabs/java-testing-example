Feature: Login

  Scenario: Successful login
    Given a valid username "demo-user" and password "demo-pass"
    When the user submits the login form
    Then the user should leave the login page
