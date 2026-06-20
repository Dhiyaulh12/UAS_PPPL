package com.pad2lab.driver;

import com.pad2lab.support.TestConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {
  private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

  private DriverFactory() {
  }

  public static WebDriver createDriver() {
    WebDriver existing = DRIVER.get();
    if (existing != null) {
      return existing;
    }

    WebDriverManager.chromedriver().setup();

    ChromeOptions options = new ChromeOptions();
    options.addArguments("--window-size=1440,1024");
    options.addArguments("--disable-dev-shm-usage");
    options.addArguments("--no-sandbox");
    options.addArguments("--remote-allow-origins=*");

    String chromeBinary = resolveChromeBinary();
    if (chromeBinary != null) {
      options.setBinary(chromeBinary);
    }

    if (TestConfig.headless()) {
      options.addArguments("--headless=new");
    }

    ChromeDriver driver = new ChromeDriver(options);
    driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestConfig.timeoutSeconds()));
    driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(TestConfig.timeoutSeconds()));
    DRIVER.set(driver);
    return driver;
  }

  private static String resolveChromeBinary() {
    String property = System.getProperty("chromeBinary");
    if (property != null && !property.isBlank() && Files.exists(Path.of(property))) {
      return property;
    }

    String envBin = System.getenv("CHROME_BIN");
    if (envBin == null || envBin.isBlank()) {
      envBin = System.getenv("CHROME_BINARY");
    }
    if (envBin != null && !envBin.isBlank() && Files.exists(Path.of(envBin))) {
      return envBin;
    }

    String[] candidates = new String[] {
        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe",
        "C:\\Program Files (x86)\\Google\\Chrome\\Application\\chrome.exe",
        System.getenv("LOCALAPPDATA") == null ? "" : System.getenv("LOCALAPPDATA") + "\\Google\\Chrome\\Application\\chrome.exe",
        "/Applications/Google Chrome.app/Contents/MacOS/Google Chrome",
        "/Applications/Chromium.app/Contents/MacOS/Chromium",
        "/usr/bin/google-chrome",
        "/usr/bin/chromium",
        "/usr/bin/chromium-browser"
    };

    for (String candidate : candidates) {
      if (candidate != null && !candidate.isBlank() && Files.exists(Path.of(candidate))) {
        return candidate;
      }
    }

    // No manual binary found. Let ChromeDriver/Selenium Manager detect installed Chrome.
    return null;
  }

  public static WebDriver getDriver() {
    WebDriver driver = DRIVER.get();
    if (driver == null) {
      return createDriver();
    }
    return driver;
  }

  public static void quitDriver() {
    WebDriver driver = DRIVER.get();
    if (driver != null) {
      driver.quit();
      DRIVER.remove();
    }
  }
}
