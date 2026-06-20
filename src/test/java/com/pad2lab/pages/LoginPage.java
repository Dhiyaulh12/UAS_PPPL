package com.pad2lab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
  private final By emailInput = By.id("email");
  private final By passwordInput = By.id("password");
  private final By roleSelect = By.id("role");
  private final By loginButton = By.xpath("//button[normalize-space()='Masuk']");

  public LoginPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPath("/login");
  }

  public boolean isDisplayed() {
    return displayed(emailInput) && displayed(passwordInput) && textVisible("Selamat Datang");
  }

  public void login(String email, String password, String roleValue) {
    type(emailInput, email);
    type(passwordInput, password);
    selectByValue(roleSelect, roleValue);
    click(loginButton);
  }

  public void demoLoginMahasiswa() {
    click(By.xpath("//button[.//p[normalize-space()='Mahasiswa']]"));
  }

  public void demoLoginAsisten() {
    click(By.xpath("//button[.//p[normalize-space()='Asisten Praktikum']]"));
  }

  public void demoLoginAdmin() {
    click(By.xpath("//button[.//p[normalize-space()='Admin']]"));
  }

  public boolean errorContains(String message) {
    return textVisible(message);
  }
}
