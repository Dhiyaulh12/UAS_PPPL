package com.pad2lab.steps;

import com.pad2lab.driver.DriverFactory;
import com.pad2lab.pages.AdminPages;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class RoleAccessSteps {
  private final WebDriver driver = DriverFactory.getDriver();
  private final AdminPages adminPages = new AdminPages(driver);

  @Given("I open the admin approvals page")
  public void iOpenTheAdminApprovalsPage() {
    adminPages.openApprovals();
  }

  @When("I open the user management page")
  public void iOpenTheUserManagementPage() {
    adminPages.openUsers();
  }

  @When("I open the reports page")
  public void iOpenTheReportsPage() {
    adminPages.openReports();
  }

  @When("I open the approvals queue page")
  public void iOpenTheApprovalsQueuePage() {
    adminPages.openApprovals();
  }

  @Then("the user management page should be displayed")
  public void theUserManagementPageShouldBeDisplayed() {
    Assertions.assertTrue(adminPages.userManagementVisible(), "User management page should be visible for admin");
  }

  @Then("the reports page should be displayed")
  public void theReportsPageShouldBeDisplayed() {
    Assertions.assertTrue(adminPages.reportsVisible(), "Reports page should be visible for admin");
  }

  @Then("the approvals queue page should be displayed")
  public void theApprovalsQueuePageShouldBeDisplayed() {
    Assertions.assertTrue(adminPages.approvalsVisible(), "Approvals page should be visible for assistant/admin");
  }

  @Then("the access denied message should be displayed")
  public void theAccessDeniedMessageShouldBeDisplayed() {
    Assertions.assertTrue(adminPages.accessDeniedVisible(), "Access denied message should be visible");
  }
}
