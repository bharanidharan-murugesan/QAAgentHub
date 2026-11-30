package com.automation.utils;

import com.automation.exceptions.FrameworkException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;
import java.util.Locale;

public final class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static WebDriver createDriver(String requestedBrowser) {
        String browser = requestedBrowser == null || requestedBrowser.isBlank()
                ? ConfigReader.get("browser")
                : requestedBrowser.trim();
        if (browser.isBlank()) {
            browser = "chrome";
        }

        try {
            WebDriver driver = switch (browser.toLowerCase(Locale.ROOT)) {
                case "chrome" -> new ChromeDriver(chromeOptions());
                case "edge" -> new EdgeDriver(edgeOptions());
                default -> throw new FrameworkException("Unsupported browser: " + browser + ". Use chrome or edge.");
            };
            DRIVER.set(driver);
            driver.manage().timeouts().pageLoadTimeout(
                    Duration.ofSeconds(Long.parseLong(ConfigReader.get("page.load.timeout"))));
            driver.manage().timeouts().scriptTimeout(
                    Duration.ofSeconds(Long.parseLong(ConfigReader.get("script.timeout"))));
            return driver;
        } catch (WebDriverException | NumberFormatException exception) {
            quitDriver();
            throw new FrameworkException("Unable to initialize browser: " + browser, exception);
        }
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new FrameworkException("WebDriver has not been initialized for this thread.");
        }
        return driver;
    }

    public static WebDriver getDriverOrNull() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (WebDriverException exception) {
            throw new FrameworkException("Unable to close the browser session.", exception);
        } finally {
            DRIVER.remove();
        }
    }

    private static ChromeOptions chromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        if (Boolean.parseBoolean(ConfigReader.get("browser.headless"))) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static EdgeOptions edgeOptions() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--disable-notifications");
        if (Boolean.parseBoolean(ConfigReader.get("browser.headless"))) {
            options.addArguments("--headless=new");
        }
        return options;
    }
}
