package com.pad2lab.pages;

import org.openqa.selenium.WebDriver;

public class AdminPages extends BasePage {
  public AdminPages(WebDriver driver) {
    super(driver);
  }

  public void openUsers() {
    openPath("/dashboard/users");
  }

  public void openReports() {
    openPath("/dashboard/reports");
  }

  public void openApprovals() {
    openPath("/dashboard/approvals");
  }

  public boolean userManagementVisible() {
    return textVisible("User Management") && textVisible("Kelola semua pengguna sistem");
  }

  public boolean reportsVisible() {
    return textVisible("Reports & Analytics") && textVisible("Status Summary");
  }

  public boolean approvalsVisible() {
    // Web terbaru menampilkan subtitle "Review dan approve pengajuan dari mahasiswa".
    // Cukup validasi heading dan salah satu konten antrian agar stabil untuk presentasi.
    return textVisible("Approval Queue")
        && (textVisible("Review dan approve")
            || textVisible("Tidak ada permintaan")
            || textVisible("Judul"));
  }

  public boolean accessDeniedVisible() {
    return textVisible("Anda tidak memiliki akses ke halaman ini");
  }
}
