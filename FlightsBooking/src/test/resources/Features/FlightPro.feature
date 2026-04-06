Feature: Cleartrip Flight Search Functionality

  Scenario: Verify user can search for one-way flights on Cleartrip
    Given User launches the Cleartrip website
    When User dismisses any sign-in popup if displayed
    And User selects Flights option
    And User chooses One Way journey
    And User enters From city using suggestion list
    And User enters To city using suggestion list
    And User selects a future departure date
    And User clicks on Search flights button
    Then User should see flight results displayed
    And Each result should show airline name and price