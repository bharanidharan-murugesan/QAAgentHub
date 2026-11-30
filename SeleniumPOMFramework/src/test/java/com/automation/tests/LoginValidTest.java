package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.exceptions.FrameworkException;
import com.automation.pages.LoginPage;
import com.automation.support.TestDataResolver;
import com.automation.utils.ConfigReader;
import com.automation.utils.ExcelUtils;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

public class LoginValidTest extends BaseTest {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoginValidTest.class);

    @DataProvider(name = "validLoginData")
    public Object[][] validLoginData() {
        Path dataFile = Paths.get(ConfigReader.get("testdata.excel.path"));
        if (dataFile.toString().isBlank()) {
            dataFile = Paths.get("testdata", "LoginTestData.xlsx");
        }
        try {
            List<Map<String, String>> rows = ExcelUtils.readRows(dataFile, "ValidLogin");
            List<Map<String, String>> validRows = rows.stream()
                    .filter(row -> "SUCCESS".equalsIgnoreCase(row.getOrDefault("expectedOutcome", "")))
                    .toList();
            if (validRows.isEmpty()) {
                throw new FrameworkException("No valid-login rows with expectedOutcome=SUCCESS were found in " + dataFile);
            }
            return validRows.stream().map(row -> new Object[]{row}).toArray(Object[][]::new);
        } catch (IOException exception) {
            throw new FrameworkException("Unable to load valid-login data from " + dataFile, exception);
        }
    }

    @Test(dataProvider = "validLoginData", groups = {"login", "positive", "smoke"})
    @Epic("Salesforce CRM")
    @Feature("Login")
    @Story("Successful authentication")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verifies valid Salesforce authentication for each configured Remember Me test-data row.")
    public void validCredentialsAuthenticate(Map<String, String> row) {
        String username = TestDataResolver.requiredEnvironmentValue(row.get("usernameEnv"));
        String password = TestDataResolver.requiredEnvironmentValue(row.get("passwordEnv"));
        TestDataResolver.requiredConfig(
                "salesforce.login.password.xpath",
                "inspect the password step in the authorized Salesforce test organization's DOM");
        String authenticatedPattern = TestDataResolver.requiredConfig(
                "application.authenticated.url.regex",
                "configure the verified authenticated landing-page URL pattern");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        boolean rememberMe = Boolean.parseBoolean(row.getOrDefault("rememberMe", "false"));
        loginPage.setRememberMe(rememberMe);
        Assert.assertEquals(loginPage.isRememberMeSelected(), rememberMe, "Remember Me selection did not match test data.");

        LOGGER.info("Executing valid-login scenario {} with Remember Me {}.",
                row.getOrDefault("scenarioId", "unnamed"), rememberMe);
        loginPage.clickLogin();
        loginPage.waitForAuthenticatedUrl(authenticatedPattern);
        Assert.assertTrue(loginPage.isAuthenticatedUrl(authenticatedPattern),
                "The browser did not reach the configured authenticated landing page.");
    }
}
