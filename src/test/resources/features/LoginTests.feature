Feature: Login feature

  Scenario: Login Success
    //Given I open browser
    Given I open Login Page
    When I enter email "demo@example.com"
    And I enter password "DEMO_PASSWORD"
    And I submit
    Then I am logged in

  Scenario: Login incorrect password
    Given I open Login Page
    When I enter email "demo@example.com"
    And I enter incorrect password "wrong-password"
    And I submit
    Then I am not logged in

  Scenario: Login Not existing email
    Given I open Login Page
    When I enter not existing email "notexisting@example.com"
    And I enter password "DEMO_PASSWORD"
    And I submit
    Then I am not logged in

  Scenario: Empty login and password
    Given I open Login Page
    When I don't enter email ""
    And I don't enter password ""
    And I submit
    Then I am not logged in