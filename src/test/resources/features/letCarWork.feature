Feature: LetCarWork
  Scenario: Filling details for your car to rent with valid data
    Given User launches Chrome browser
    When User opens ilCarro HomePage
    And User clicks on Let car work link
    And User fills all fields
    And User clicks on Submit button
    Then User verifies car is submitted
