package com.pad2lab.hooks;

import com.pad2lab.driver.DriverFactory;
import com.pad2lab.support.TestConfig;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.CountDownLatch;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {
  @Before
  public void beforeScenario() {
    WebDriver driver = DriverFactory.createDriver();
    driver.manage().deleteAllCookies();
    try {
      driver.get(TestConfig.baseUrl());
      ((JavascriptExecutor) driver).executeScript("localStorage.clear(); sessionStorage.clear();");
    } catch (Exception exception) {
      System.err.println("Unable to clear browser storage before scenario: " + exception.getMessage());
    }
  }

  @After
  public void afterScenario(Scenario scenario) {
    WebDriver driver = DriverFactory.getDriver();
    if (scenario.isFailed() && driver != null) {
      try {
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        scenario.attach(screenshot, "image/png", "failure-screenshot");
        Path outputDir = Paths.get("target", "screenshots");
        Files.createDirectories(outputDir);
        String safeName = scenario.getName().replaceAll("[^a-zA-Z0-9._-]", "_");
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        Files.write(outputDir.resolve(timestamp + "-" + safeName + ".png"), screenshot);
      } catch (Exception exception) {
        System.err.println("Unable to save screenshot: " + exception.getMessage());
      }
    }

    try {
      if (TestConfig.keepBrowserOpen()) {
        long seconds = TestConfig.keepBrowserOpenSeconds();
        if (seconds > 0) {
          System.out.println("Keeping browser open for " + seconds + " seconds...");
          Thread.sleep(seconds * 1000);
          DriverFactory.quitDriver();
          return;
        }
        System.out.println("Browser will stay open. Stop the test process to close it.");
        new CountDownLatch(1).await();
      }
    } catch (InterruptedException exception) {
      Thread.currentThread().interrupt();
    }

    DriverFactory.quitDriver();
  }
}
