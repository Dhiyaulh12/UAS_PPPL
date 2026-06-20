package com.pad2lab.support;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class TestConfig {
  private static final Properties PROPERTIES = load();

  private TestConfig() {
  }

  public static String baseUrl() {
    return value("baseUrl", "http://localhost:3000");
  }

  public static boolean headless() {
    return Boolean.parseBoolean(value("headless", "true"));
  }

  public static long timeoutSeconds() {
    return Long.parseLong(value("timeoutSeconds", "20"));
  }

  public static long demoDelayMs() {
    return Long.parseLong(value("demoDelayMs", "0"));
  }

  public static boolean keepBrowserOpen() {
    return Boolean.parseBoolean(value("keepBrowserOpen", "false"));
  }

  public static long keepBrowserOpenSeconds() {
    return Long.parseLong(value("keepBrowserOpenSeconds", "0"));
  }

  private static String value(String key, String defaultValue) {
    return System.getProperty(key, PROPERTIES.getProperty(key, defaultValue));
  }

  private static Properties load() {
    Properties properties = new Properties();
    try (InputStream inputStream = TestConfig.class.getClassLoader().getResourceAsStream("config.properties")) {
      if (inputStream != null) {
        properties.load(inputStream);
      }
    } catch (IOException exception) {
      throw new IllegalStateException("Unable to load config.properties", exception);
    }
    return properties;
  }
}
