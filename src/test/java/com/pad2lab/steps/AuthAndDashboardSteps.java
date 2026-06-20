package com.pad2lab.steps;

import com.pad2lab.driver.DriverFactory;
import com.pad2lab.pages.DashboardPage;
import com.pad2lab.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class AuthAndDashboardSteps {
  private final WebDriver driver = DriverFactory.getDriver();
  private final LoginPage loginPage = new LoginPage(driver);
  private final DashboardPage dashboardPage = new DashboardPage(driver);

  @Given("I open the login page")
  public void iOpenTheLoginPage() {
    loginPage.open();
  }

  @Given("I open the dashboard page")
  public void iOpenTheDashboardPage() {
    dashboardPage.open();
  }

  @Then("the login page should be displayed")
  public void theLoginPageShouldBeDisplayed() {
    Assertions.assertTrue(loginPage.isDisplayed(), "Login page should be displayed");
  }

  @When("I login as mahasiswa using demo account")
  public void iLoginAsMahasiswaUsingDemoAccount() {
    loginPage.demoLoginMahasiswa();
  }

  @When("I login as asisten using demo account")
  public void iLoginAsAsistenUsingDemoAccount() {
    loginPage.demoLoginAsisten();
  }

  @When("I login as admin using demo account")
  public void iLoginAsAdminUsingDemoAccount() {
    loginPage.demoLoginAdmin();
  }

  @Given("I am logged in as mahasiswa")
  public void iAmLoggedInAsMahasiswa() {
    loginPage.open();
    loginPage.login("mahasiswa@pad2lab.edu", "password123", "mahasiswa");
    dashboardPage.waitUntilDisplayed();
  }

  @Given("I am logged in as asisten")
  public void iAmLoggedInAsAsisten() {
    loginPage.open();
    loginPage.login("asisten@pad2lab.edu", "password123", "asisten_praktikum");
    dashboardPage.waitUntilDisplayed();
  }

  @Given("I am logged in as admin")
  public void iAmLoggedInAsAdmin() {
    loginPage.open();
    loginPage.login("admin@pad2lab.edu", "password123", "admin");
    dashboardPage.waitUntilDisplayed();
  }

  @When("I login with invalid password")
  public void iLoginWithInvalidPassword() {
    loginPage.login("mahasiswa@pad2lab.edu", "salahpassword", "mahasiswa");
  }

  @Then("the mahasiswa dashboard should be displayed")
  public void theMahasiswaDashboardShouldBeDisplayed() {
    dashboardPage.waitUntilDisplayed();
    Assertions.assertTrue(dashboardPage.hasMahasiswaContent(), "Mahasiswa dashboard content should be visible");
  }

  @Then("the asisten dashboard should be displayed")
  public void theAsistenDashboardShouldBeDisplayed() {
    dashboardPage.waitUntilDisplayed();
    Assertions.assertTrue(dashboardPage.hasAsistenContent(), "Asisten dashboard content should be visible");
  }

  @Then("the admin dashboard should be displayed")
  public void theAdminDashboardShouldBeDisplayed() {
    dashboardPage.waitUntilDisplayed();
    Assertions.assertTrue(dashboardPage.hasAdminContent(), "Admin dashboard content should be visible");
  }

  @Then("the browser should be redirected to the login page")
  public void theBrowserShouldBeRedirectedToTheLoginPage() {
    loginPage.waitForUrlContains("/login");
    Assertions.assertTrue(loginPage.isDisplayed(), "User should be redirected to login page");
  }

  @Then("the invalid login error should be displayed")
  public void theInvalidLoginErrorShouldBeDisplayed() {
    Assertions.assertTrue(loginPage.errorContains("Email atau password salah"), "Invalid login error should be visible");
  }

  @When("I logout from the dashboard")
  public void iLogoutFromTheDashboard() {
    dashboardPage.logout();
  }
}
