Feature: Authentication and role based dashboard
  Scenario: Unauthenticated user is redirected from dashboard to login page
    Given I open the dashboard page
    Then the browser should be redirected to the login page

  Scenario: Login as mahasiswa using demo account
    Given I open the login page
    When I login as mahasiswa using demo account
    Then the mahasiswa dashboard should be displayed

  Scenario: Login as asisten using demo account
    Given I open the login page
    When I login as asisten using demo account
    Then the asisten dashboard should be displayed

  Scenario: Login as admin using demo account
    Given I open the login page
    When I login as admin using demo account
    Then the admin dashboard should be displayed

  Scenario: Invalid password is rejected
    Given I open the login page
    When I login with invalid password
    Then the invalid login error should be displayed

  Scenario: User can logout from dashboard
    Given I am logged in as mahasiswa
    When I logout from the dashboard
    Then the login page should be displayed
