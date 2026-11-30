package com.automation.utils;

import com.automation.exceptions.FrameworkException;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

public final class WaitUtils {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(Long.parseLong(ConfigReader.get("explicit.wait"))));
    }

    public WebElement visible(WebElement element, String description) {
        try {
            return wait.until(ExpectedConditions.visibilityOf(element));
        } catch (TimeoutException | StaleElementReferenceException exception) {
            throw new FrameworkException("Timed out waiting for visible element: " + description, exception);
        }
    }

    public WebElement visible(By xpath, String description) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(xpath));
        } catch (TimeoutException | StaleElementReferenceException exception) {
            throw new FrameworkException("Timed out waiting for visible element: " + description, exception);
        }
    }

    public WebElement present(By xpath, String description) {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(xpath));
        } catch (TimeoutException | StaleElementReferenceException exception) {
            throw new FrameworkException("Timed out waiting for element presence: " + description, exception);
        }
    }

    public WebElement clickable(WebElement element, String description) {
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(element));
        } catch (TimeoutException | StaleElementReferenceException exception) {
            throw new FrameworkException("Timed out waiting for clickable element: " + description, exception);
        }
    }

    public void click(WebElement element, String description) {
        try {
            clickable(element, description).click();
        } catch (ElementClickInterceptedException | StaleElementReferenceException exception) {
            throw new FrameworkException("Unable to click element: " + description, exception);
        } catch (WebDriverException exception) {
            throw new FrameworkException("Browser error while clicking element: " + description, exception);
        }
    }

    public boolean urlMatches(String regularExpression) {
        try {
            return wait.until(driver -> driver.getCurrentUrl().matches(regularExpression));
        } catch (TimeoutException exception) {
            throw new FrameworkException("Timed out waiting for URL to match the configured authenticated-page pattern.", exception);
        }
    }

    public WebDriver getDriver() {
        return driver;
    }
}
