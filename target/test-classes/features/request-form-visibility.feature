Feature: Student request page and form visibility
  Scenario: Open research request form
    Given I am logged in as mahasiswa
    When I open the research request page
    And I open the research request form
    Then the research request form should be displayed

  Scenario: Open plant identification form
    Given I am logged in as mahasiswa
    When I open the plant identification page
    And I open the plant identification form
    Then the plant identification form should be displayed

  Scenario: Open equipment loan form
    Given I am logged in as mahasiswa
    When I open the equipment loan page
    And I open the equipment loan form
    Then the equipment loan form should be displayed

  Scenario: Open overtime request form
    Given I am logged in as mahasiswa
    When I open the overtime request page
    And I open the overtime request form
    Then the overtime request form should be displayed
