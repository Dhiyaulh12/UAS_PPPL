Feature: Role based access control
  Scenario: Unauthenticated user is redirected from admin approvals page
    Given I open the admin approvals page
    Then the browser should be redirected to the login page

  Scenario: Mahasiswa cannot access user management page
    Given I am logged in as mahasiswa
    When I open the user management page
    Then the access denied message should be displayed

  Scenario: Asisten can access approvals queue
    Given I am logged in as asisten
    When I open the approvals queue page
    Then the approvals queue page should be displayed

  Scenario: Admin can access user management page
    Given I am logged in as admin
    When I open the user management page
    Then the user management page should be displayed

  Scenario: Admin can access reports page
    Given I am logged in as admin
    When I open the reports page
    Then the reports page should be displayed
