package com.automation.base;

import com.automation.utils.ConfigReader;
import com.automation.utils.DriverFactory;
import com.automation.utils.ScreenshotUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public abstract class BaseTest {
    private static final Logger LOGGER = LoggerFactory.getLogger(BaseTest.class);

    protected WebDriver driver;

    @Step("Open the configured Salesforce login page")
    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional("") String browserParameter) {
        String browserOverride = System.getProperty("browser");
        String browser = browserOverride != null && !browserOverride.isBlank()
                ? browserOverride
                : browserParameter == null || browserParameter.isBlank()
                        ? ConfigReader.get("browser")
                        : browserParameter;
        driver = DriverFactory.createDriver(browser);
        String applicationUrl = ConfigReader.require("application.url");
        LOGGER.info("Starting test {} with browser {}.", getClass().getSimpleName(), browser);
        driver.get(applicationUrl);
        LOGGER.info("Navigated to configured Salesforce login URL.");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE && driver != null) {
                ScreenshotUtils.captureFailure(driver, result.getMethod().getMethodName());
            }
        } finally {
            if (driver != null) {
                DriverFactory.quitDriver();
                driver = null;
                LOGGER.info("Closed browser session for {}.", result.getMethod().getMethodName());
            }
        }
    }
}
