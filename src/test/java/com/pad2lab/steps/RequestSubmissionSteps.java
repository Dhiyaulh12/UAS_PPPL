package com.pad2lab.steps;

import com.pad2lab.driver.DriverFactory;
import com.pad2lab.pages.RequestPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class RequestSubmissionSteps {
  private final WebDriver driver = DriverFactory.getDriver();
  private final RequestPage researchPage = new RequestPage(driver, "/dashboard/research", "Research Request", "Buat Research Request");
  private final RequestPage plantPage = new RequestPage(driver, "/dashboard/plant-identification", "Plant Identification", "Buat Plant Identification Request");
  private final RequestPage equipmentPage = new RequestPage(driver, "/dashboard/equipment", "Equipment Loan", "Buat Equipment Loan Request");
  private final RequestPage overtimePage = new RequestPage(driver, "/dashboard/overtime", "Overtime Request", "Buat Overtime Request");

  private String lastTitle;

  @When("I open the research request page")
  public void iOpenTheResearchRequestPage() {
    researchPage.open();
    researchPage.waitUntilDisplayed();
  }

  @When("I open the research request form")
  public void iOpenTheResearchRequestForm() {
    researchPage.openForm();
  }

  @Then("the research request form should be displayed")
  public void theResearchRequestFormShouldBeDisplayed() {
    Assertions.assertTrue(researchPage.formTitleVisible("Form Pengajuan Research"), "Research form should be visible");
  }

  @When("I fill and submit the research request form")
  public void iFillAndSubmitTheResearchRequestForm() {
    lastTitle = "Automation Research " + System.currentTimeMillis();
    researchPage.fillResearchForm(lastTitle);
    researchPage.submit();
  }

  @When("I open the plant identification page")
  public void iOpenThePlantIdentificationPage() {
    plantPage.open();
    plantPage.waitUntilDisplayed();
  }

  @When("I open the plant identification form")
  public void iOpenThePlantIdentificationForm() {
    plantPage.openForm();
  }

  @Then("the plant identification form should be displayed")
  public void thePlantIdentificationFormShouldBeDisplayed() {
    Assertions.assertTrue(plantPage.formTitleVisible("Form Identifikasi Tanaman"), "Plant identification form should be visible");
  }

  @When("I fill and submit the plant identification form")
  public void iFillAndSubmitThePlantIdentificationForm() {
    lastTitle = "Automation Plant " + System.currentTimeMillis();
    plantPage.fillPlantIdentificationForm(lastTitle);
    plantPage.submit();
  }

  @When("I open the equipment loan page")
  public void iOpenTheEquipmentLoanPage() {
    equipmentPage.open();
    equipmentPage.waitUntilDisplayed();
  }

  @When("I open the equipment loan form")
  public void iOpenTheEquipmentLoanForm() {
    equipmentPage.openForm();
  }

  @Then("the equipment loan form should be displayed")
  public void theEquipmentLoanFormShouldBeDisplayed() {
    Assertions.assertTrue(equipmentPage.formTitleVisible("Form Peminjaman Alat"), "Equipment loan form should be visible");
  }

  @When("I fill and submit the equipment loan form")
  public void iFillAndSubmitTheEquipmentLoanForm() {
    lastTitle = "Automation Equipment " + System.currentTimeMillis();
    equipmentPage.fillEquipmentLoanForm(lastTitle);
    equipmentPage.submit();
  }

  @When("I open the overtime request page")
  public void iOpenTheOvertimeRequestPage() {
    overtimePage.open();
    overtimePage.waitUntilDisplayed();
  }

  @When("I open the overtime request form")
  public void iOpenTheOvertimeRequestForm() {
    overtimePage.openForm();
  }

  @Then("the overtime request form should be displayed")
  public void theOvertimeRequestFormShouldBeDisplayed() {
    Assertions.assertTrue(overtimePage.formTitleVisible("Form Pengajuan Overtime"), "Overtime form should be visible");
  }

  @When("I fill and submit the overtime request form")
  public void iFillAndSubmitTheOvertimeRequestForm() {
    lastTitle = "Automation Overtime " + System.currentTimeMillis();
    overtimePage.fillOvertimeForm(lastTitle);
    overtimePage.submit();
  }

  @Then("the request success message should be displayed")
  public void theRequestSuccessMessageShouldBeDisplayed() {
    RequestPage activePage = new RequestPage(driver, "", "", "");
    Assertions.assertTrue(activePage.successOrListContains(lastTitle), "Request success message or submitted request title should be visible");
  }
}
