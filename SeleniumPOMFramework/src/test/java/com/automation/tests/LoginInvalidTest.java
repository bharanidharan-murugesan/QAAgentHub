package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.exceptions.FrameworkException;
import com.automation.pages.LoginPage;
import com.automation.support.TestDataResolver;
import com.automation.utils.ConfigReader;
import com.automation.utils.JsonUtils;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

public class LoginInvalidTest extends BaseTest {
    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        String configuredPath = ConfigReader.get("testdata.json.path");
        Path dataFile = configuredPath.isBlank()
                ? Paths.get("testdata", "LoginTestData.json")
                : Paths.get(configuredPath);
        try {
            List<Map<String, String>> rows = JsonUtils.readObjectArray(dataFile);
            return rows.stream().map(row -> new Object[]{row}).toArray(Object[][]::new);
        } catch (IOException exception) {
            throw new FrameworkException("Unable to load invalid-login data from " + dataFile, exception);
        }
    }

    @Test(dataProvider = "invalidLoginData", groups = {"login", "negative"})
    @Epic("Salesforce CRM")
    @Feature("Login")
    @Story("Invalid credentials and input validation")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verifies negative login cases without asserting undocumented Salesforce message text.")
    public void invalidLoginDisplaysValidationOrAuthenticationError(Map<String, String> row) {
        LoginPage loginPage = new LoginPage(driver);
        String caseId = TestDataResolver.requiredValue(row, "caseId");
        String scenario = TestDataResolver.requiredValue(row, "scenario");

        if ("EMAIL_FORMAT_VALIDATION".equalsIgnoreCase(scenario)) {
            loginPage.enterUsername(TestDataResolver.resolveValue(row.get("username")));
            Assert.assertEquals(loginPage.getUsernameInputType(), "email",
                    "The Salesforce username field no longer exposes the verified email input type.");
            Assert.assertTrue(loginPage.hasEmailFormatMismatch(),
                    "The browser did not report a type mismatch for the malformed email test value.");
            return;
        }

        TestDataResolver.requiredConfig(
                "salesforce.login.password.xpath",
                "inspect the password step in the authorized Salesforce test organization's DOM");
        TestDataResolver.requiredConfig(
                "salesforce.login.error.xpath",
                "inspect the failed-login state and configure its observed error locator");
        String authenticatedPattern = TestDataResolver.requiredConfig(
                "application.authenticated.url.regex",
                "configure the verified authenticated landing-page URL pattern");
        String username = TestDataResolver.resolveValue(TestDataResolver.requiredValue(row, "username"));
        String password = TestDataResolver.resolveValue(TestDataResolver.requiredValue(row, "password"));

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        String errorMessage = loginPage.getAuthenticationError();
        Assert.assertFalse(errorMessage.isBlank(), "Expected an authentication error for scenario " + caseId + ".");
        Assert.assertFalse(loginPage.isAuthenticatedUrl(authenticatedPattern),
                "An unsuccessful login must not navigate to the authenticated application.");
    }
}
