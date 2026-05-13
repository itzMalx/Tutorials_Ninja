Feature: Search functionality

  Scenario Outline: Verify search with multiple products

    Given User opens the application
    When User searches for "<keyword>"
    Then Search result should "<result_status>"

    Examples:
      | keyword | result_status |
      | iPhone  | contain       |
      | Samsung | contain       |
      | abc     | not contain   |