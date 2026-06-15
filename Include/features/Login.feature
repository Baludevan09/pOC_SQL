

Feature: Login using DB data

 
  Scenario: Login adn Store title in DB
    Given User fetches the data from DB
    When User enters login credentials
    And User clicks login button
    Then User verifies homepage title
    And User Stores title in DB

