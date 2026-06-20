Feature: Student request submission flows
  Scenario: Submit a research request
    Given I am logged in as mahasiswa
    When I open the research request page
    And I open the research request form
    Then the research request form should be displayed
    When I fill and submit the research request form
    Then the request success message should be displayed

  Scenario: Submit a plant identification request
    Given I am logged in as mahasiswa
    When I open the plant identification page
    And I open the plant identification form
    Then the plant identification form should be displayed
    When I fill and submit the plant identification form
    Then the request success message should be displayed

  Scenario: Submit an equipment loan request
    Given I am logged in as mahasiswa
    When I open the equipment loan page
    And I open the equipment loan form
    Then the equipment loan form should be displayed
    When I fill and submit the equipment loan form
    Then the request success message should be displayed

  Scenario: Submit an overtime request
    Given I am logged in as mahasiswa
    When I open the overtime request page
    And I open the overtime request form
    Then the overtime request form should be displayed
    When I fill and submit the overtime request form
    Then the request success message should be displayed
