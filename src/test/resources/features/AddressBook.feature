Feature: Address Book Functionality
  Scenario: Add new address using data table
    Given User logs into the application
    When User enters address details
      | firstname | John            |
      | lastname  | Doe             |
      | address1  | 123 Main Street |
      | city      | Chennai         |
      | postcode  | 600001          |
      | country   | India           |
      | region    | Tamil Nadu      |
    Then Address should be added successfully