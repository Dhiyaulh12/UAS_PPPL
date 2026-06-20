package com.pad2lab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
  public DashboardPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPath("/dashboard");
  }

  public void waitUntilDisplayed() {
    waitForUrlContains("/dashboard");
    waitForText("Menu Utama");
  }

  public boolean hasMahasiswaContent() {
    return textVisible("Selamat datang, Ahmad Rizki!")
        && textVisible("Kelola pengajuan")
        && textVisible("Research Request")
        && textVisible("Plant Identification")
        && textVisible("Equipment Loan")
        && textVisible("Overtime Request");
  }

  public boolean hasAsistenContent() {
    // Web terbaru memakai nama demo "Siti Nur Aini" dan deskripsi "monitoring mahasiswa".
    // Assertion dibuat lebih fleksibel agar tidak gagal hanya karena variasi sapaan/nama.
    return textVisible("Selamat datang")
        && textVisible("Kelola praktikum")
        && textVisible("monitoring mahasiswa")
        && textVisible("All Requests")
        && textVisible("Overtime Request")
        && textVisible("Approvals Queue");
  }

  public boolean hasAdminContent() {
    // Web terbaru memakai nama demo "Dr. Budi Santoso".
    // Assertion fokus pada konten role admin, bukan nama lengkap yang mudah berubah.
    return textVisible("Selamat datang")
        && textVisible("Kelola sistem")
        && textVisible("semua pengguna")
        && textVisible("All Requests")
        && textVisible("User Management")
        && textVisible("Reports");
  }

  public boolean containsText(String text) {
    return textVisible(text);
  }

  public void logout() {
    click(By.xpath("//button[.//span[normalize-space()='Logout'] or normalize-space()='Logout']"));
  }
}
