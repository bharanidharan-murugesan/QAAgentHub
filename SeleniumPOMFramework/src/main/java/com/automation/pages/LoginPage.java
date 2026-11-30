package com.automation.pages;

import com.automation.exceptions.FrameworkException;
import com.automation.utils.ConfigReader;
import com.automation.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class LoginPage {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoginPage.class);

    private final WebDriver driver;
    private final WaitUtils waits;

    @FindBy(xpath = "//input[@id='username']")
    private WebElement username;

    @FindBy(xpath = "//input[@id='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//input[@id='rememberUn']")
    private WebElement rememberMe;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waits = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String value) {
        try {
            WebElement field = waits.visible(username, "Salesforce username/email field");
            field.clear();
            field.sendKeys(value);
            LOGGER.info("Entered username/email test data.");
        } catch (WebDriverException exception) {
            throw new FrameworkException("Unable to enter the username/email field.", exception);
        }
    }

    public void enterPassword(String value) {
        String xpath = ConfigReader.get("salesforce.login.password.xpath");
        if (xpath.isBlank()) {
            throw new FrameworkException(
                    "Set salesforce.login.password.xpath after inspecting the password step in the authorized test organization's DOM.");
        }
        try {
            WebElement field = waits.visible(By.xpath(xpath), "Salesforce password field");
            field.clear();
            field.sendKeys(value);
            LOGGER.info("Entered password test data.");
        } catch (WebDriverException exception) {
            throw new FrameworkException("Unable to enter the configured password field.", exception);
        }
    }

    public void setRememberMe(boolean selected) {
        try {
            WebElement checkbox = waits.clickable(rememberMe, "Salesforce Remember Me checkbox");
            if (checkbox.isSelected() != selected) {
                checkbox.click();
            }
            LOGGER.info("Set Remember Me selection to {}.", selected);
        } catch (WebDriverException exception) {
            throw new FrameworkException("Unable to set the Remember Me checkbox.", exception);
        }
    }

    @Step("Read Remember Me selection")
    public boolean isRememberMeSelected() {
        try {
            return waits.visible(rememberMe, "Salesforce Remember Me checkbox").isSelected();
        } catch (WebDriverException exception) {
            throw new FrameworkException("Unable to read the Remember Me checkbox state.", exception);
        }
    }

    @Step("Submit the Salesforce login form")
    public void clickLogin() {
        waits.click(loginButton, "Salesforce Log In button");
        LOGGER.info("Submitted the Salesforce login form.");
    }

    @Step("Read username input type")
    public String getUsernameInputType() {
        try {
            return waits.visible(username, "Salesforce username/email field").getAttribute("type");
        } catch (WebDriverException exception) {
            throw new FrameworkException("Unable to read the username/email input type.", exception);
        }
    }

    @Step("Check native email-format validation")
    public boolean hasEmailFormatMismatch() {
        try {
            Object result = ((JavascriptExecutor) driver).executeScript(
                    "return arguments[0].validity.typeMismatch;", waits.visible(username, "Salesforce username/email field"));
            return Boolean.TRUE.equals(result);
        } catch (WebDriverException exception) {
            throw new FrameworkException("Unable to inspect browser email-format validation.", exception);
        }
    }

    @Step("Read authentication error")
    public String getAuthenticationError() {
        String xpath = ConfigReader.get("salesforce.login.error.xpath");
        if (xpath.isBlank()) {
            throw new FrameworkException(
                    "Set salesforce.login.error.xpath from the observed failed-login state before running authentication-error tests.");
        }
        try {
            return waits.visible(By.xpath(xpath), "Salesforce authentication error").getText().trim();
        } catch (WebDriverException exception) {
            throw new FrameworkException("Unable to read the Salesforce authentication error.", exception);
        }
    }

    public boolean isAuthenticatedUrl(String regularExpression) {
        if (regularExpression == null || regularExpression.isBlank()) {
            throw new FrameworkException("An approved authenticated URL regular expression is required for login assertions.");
        }
        try {
            Pattern pattern = Pattern.compile(regularExpression);
            return pattern.matcher(driver.getCurrentUrl()).matches();
        } catch (PatternSyntaxException exception) {
            throw new FrameworkException("Configured authenticated URL regular expression is invalid.", exception);
        } catch (WebDriverException exception) {
            throw new FrameworkException("Unable to read the current browser URL.", exception);
        }
    }

    @Step("Wait for the configured authenticated landing page")
    public void waitForAuthenticatedUrl(String regularExpression) {
        if (regularExpression == null || regularExpression.isBlank()) {
            throw new FrameworkException("An approved authenticated URL regular expression is required for login assertions.");
        }
        try {
            Pattern.compile(regularExpression);
            waits.urlMatches(regularExpression);
        } catch (PatternSyntaxException exception) {
            throw new FrameworkException("Configured authenticated URL regular expression is invalid.", exception);
        }
    }
}
