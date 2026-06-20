package com.pad2lab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RequestPage extends BasePage {
  private final String path;
  private final String pageTitle;
  private final String createButtonText;

  public RequestPage(WebDriver driver, String path, String pageTitle, String createButtonText) {
    super(driver);
    this.path = path;
    this.pageTitle = pageTitle;
    this.createButtonText = createButtonText;
  }

  public void open() {
    openPath(path);
  }

  public void waitUntilDisplayed() {
    waitForUrlContains(path);
    waitForText(pageTitle);
  }

  public boolean isDisplayed() {
    return textVisible(pageTitle);
  }

  public void openForm() {
    click(By.xpath("//button[contains(normalize-space(), '" + createButtonText + "')]"));
    waitForFormField("title");
  }

  public boolean formTitleVisible(String title) {
    return textVisible(title);
  }

  public boolean successMessageVisible() {
    return waitForEitherText("Request berhasil dibuat", "Request berhasil");
  }

  public void submit() {
    click(By.xpath("//button[@type='submit' and contains(normalize-space(), 'Kirim Pengajuan')]"));
  }

  public boolean listContains(String title) {
    return textVisible(title);
  }

  public boolean successOrListContains(String title) {
    return waitForEitherText("Request berhasil dibuat", title);
  }

  public void fillResearchForm(String title) {
    jsAutoFillCurrentForm(title);
    jsSetValueByNameIfPresent("title", title);
    jsSetValueByNameIfPresent("description", "Automation test untuk pengajuan research");
    jsSetValueByNameIfPresent("researchTitle", "Pengujian Otomatis Sistem PAD Lab");
    jsSetValueByNameIfPresent("researchArea", "PAD Lab Room A");
    jsSetValueByNameIfPresent("researchStartDate", "2026-06-20");
    jsSetValueByNameIfPresent("researchEndDate", "2026-06-25");
  }

  public void fillPlantIdentificationForm(String title) {
    jsAutoFillCurrentForm(title);
    jsSetValueByNameIfPresent("title", title);
    jsSetValueByNameIfPresent("description", "Automation test untuk identifikasi tanaman");
    jsSetValueByNameIfPresent("plantSpecies", "Aloe Vera");
    jsSetValueByNameIfPresent("plantLocation", "Area PAD Garden");
  }

  public void fillEquipmentLoanForm(String title) {
    jsAutoFillCurrentForm(title);
    jsSetValueByNameIfPresent("title", title);
    jsSetValueByNameIfPresent("description", "Automation test untuk peminjaman alat");
    jsSetValueByNameIfPresent("equipmentName", "Digital Microscope");
    jsSetValueByNameIfPresent("equipmentQuantity", "1");
    jsSetValueByNameIfPresent("loanStartDate", "2026-06-20");
    jsSetValueByNameIfPresent("loanEndDate", "2026-06-22");
  }

  public void fillOvertimeForm(String title) {
    jsAutoFillCurrentForm(title);
    jsSetValueByNameIfPresent("title", title);
    jsSetValueByNameIfPresent("description", "Automation test untuk pengajuan overtime");
    jsSetValueByNameIfPresent("overtimeDate", "2026-06-20");
    jsSetValueByNameIfPresent("overtimeHours", "3");
    jsSetValueByNameIfPresent("overtimeReason", "Menyelesaikan pengujian data laboratorium");
  }
}
