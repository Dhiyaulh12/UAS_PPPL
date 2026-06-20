package com.pad2lab.pages;

import com.pad2lab.support.TestConfig;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
  protected final WebDriver driver;
  protected final WebDriverWait wait;

  protected BasePage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.timeoutSeconds()));
  }

  protected void openPath(String path) {
    pauseForDemo();
    driver.get(TestConfig.baseUrl() + path);
  }

  protected WebElement visible(By locator) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  protected WebElement present(By locator) {
    return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
  }

  protected WebElement clickable(By locator) {
    return wait.until(ExpectedConditions.elementToBeClickable(locator));
  }

  protected void click(By locator) {
    pauseForDemo();
    WebElement element = clickable(locator);
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    element.click();
  }

  protected void type(By locator, String value) {
    pauseForDemo();
    WebElement element = visible(locator);
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    element.clear();
    element.sendKeys(value);
  }

  protected void selectByValue(By locator, String value) {
    pauseForDemo();
    new Select(visible(locator)).selectByValue(value);
  }

  protected boolean displayed(By locator) {
    try {
      return visible(locator).isDisplayed();
    } catch (RuntimeException exception) {
      return false;
    }
  }

  protected boolean textVisible(String text) {
    return displayed(By.xpath("//*[contains(normalize-space(), '" + text + "')]"));
  }

  protected void waitForText(String text) {
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(normalize-space(), '" + text + "')]")));
  }

  public void waitForUrlContains(String part) {
    wait.until(ExpectedConditions.urlContains(part));
  }

  public boolean urlContains(String part) {
    return driver.getCurrentUrl().contains(part);
  }

  protected void clearBrowserStorage() {
    ((JavascriptExecutor) driver).executeScript("localStorage.clear(); sessionStorage.clear();");
  }

  protected String currentUrl() {
    return driver.getCurrentUrl();
  }

  protected void pauseForDemo() {
    long delayMs = TestConfig.demoDelayMs();
    if (delayMs <= 0) {
      return;
    }

    try {
      Thread.sleep(delayMs);
    } catch (InterruptedException exception) {
      Thread.currentThread().interrupt();
    }
  }

  protected boolean eventuallyDisplayed(By locator) {
    try {
      visible(locator);
      return true;
    } catch (TimeoutException exception) {
      return false;
    }
  }

  protected void waitForFormField(String name) {
    wait.until(driver -> !driver.findElements(By.cssSelector("form [name='" + name + "']")).isEmpty());
  }

  protected boolean jsSetValueByNameIfPresent(String name, String value) {
    List<WebElement> elements = driver.findElements(By.cssSelector("form [name='" + name + "']"));
    if (elements.isEmpty()) {
      elements = driver.findElements(By.cssSelector("[name='" + name + "']"));
    }
    if (elements.isEmpty()) {
      return false;
    }

    WebElement element = elements.get(0);
    ((JavascriptExecutor) driver).executeScript(
        "const el = arguments[0];" +
        "const value = arguments[1];" +
        "el.scrollIntoView({block:'center'});" +
        "const tag = el.tagName.toLowerCase();" +
        "const proto = tag === 'textarea' ? HTMLTextAreaElement.prototype : HTMLInputElement.prototype;" +
        "const setter = Object.getOwnPropertyDescriptor(proto, 'value').set;" +
        "setter.call(el, value);" +
        "el.dispatchEvent(new Event('input', { bubbles: true }));" +
        "el.dispatchEvent(new Event('change', { bubbles: true }));" +
        "el.dispatchEvent(new KeyboardEvent('keyup', { bubbles: true }));",
        element,
        value
    );
    pauseForDemo();
    return true;
  }

  protected void jsAutoFillCurrentForm(String title) {
    wait.until(driver -> ((JavascriptExecutor) driver).executeScript("return !!document.querySelector('form')").equals(Boolean.TRUE));
    ((JavascriptExecutor) driver).executeScript(
        "const form = document.querySelector('form');" +
        "if (!form) return;" +
        "const setValue = (el, value) => {" +
        "  el.scrollIntoView({block:'center'});" +
        "  const tag = el.tagName.toLowerCase();" +
        "  const proto = tag === 'textarea' ? HTMLTextAreaElement.prototype : HTMLInputElement.prototype;" +
        "  const setter = Object.getOwnPropertyDescriptor(proto, 'value').set;" +
        "  setter.call(el, value);" +
        "  el.dispatchEvent(new Event('input', { bubbles: true }));" +
        "  el.dispatchEvent(new Event('change', { bubbles: true }));" +
        "};" +
        "const fields = Array.from(form.querySelectorAll('input, textarea'))" +
        "  .filter(el => (el.type || '').toLowerCase() !== 'hidden');" +
        "for (const el of fields) {" +
        "  const name = (el.getAttribute('name') || '').toLowerCase();" +
        "  const type = (el.getAttribute('type') || '').toLowerCase();" +
        "  if (name === 'title') { setValue(el, arguments[0]); continue; }" +
        "  if (type === 'date') { setValue(el, '2026-06-20'); continue; }" +
        "  if (type === 'number') { setValue(el, name.includes('hour') ? '3' : '1'); continue; }" +
        "  if (el.tagName.toLowerCase() === 'textarea') { setValue(el, 'Automation test pengisian form PAD Lab'); continue; }" +
        "  if (name.includes('equipment')) setValue(el, 'Digital Microscope');" +
        "  else if (name.includes('species')) setValue(el, 'Aloe Vera');" +
        "  else if (name.includes('location') || name.includes('area')) setValue(el, 'PAD Lab Room A');" +
        "  else if (name.includes('researchtitle')) setValue(el, 'Pengujian Otomatis Sistem PAD Lab');" +
        "  else setValue(el, 'Automation Test');" +
        "}" ,
        title
    );
    pauseForDemo();
  }

  protected boolean waitForEitherText(String first, String second) {
    try {
      wait.until(driver -> driver.getPageSource().contains(first) || driver.getPageSource().contains(second));
      return true;
    } catch (TimeoutException exception) {
      return false;
    }
  }
}
