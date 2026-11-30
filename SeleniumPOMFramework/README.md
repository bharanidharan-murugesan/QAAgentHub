# Salesforce Selenium POM Framework

Java 25, Selenium WebDriver, PageFactory, TestNG, Maven, Allure, Apache POI, Jackson, SLF4J, and Log4j2 framework for Salesforce login-page checks.

## Setup

1. Install Java 25+ and Maven 3.9+.
2. Set `SF_VALID_USERNAME`, `SF_VALID_PASSWORD`, `SF_INVALID_USERNAME`, and `SF_INVALID_PASSWORD` in the environment when authorized non-production test accounts are available. Passwords are never stored in the repository or logged.
3. Configure `config/config.properties` or override properties with `-Dproperty=value`.
4. Inspect the login flow in the authorized Salesforce test organization. Set `salesforce.login.password.xpath` to an observed XPath for the password field and `application.authenticated.url.regex` to the approved authenticated landing-page URL pattern. The public username screen currently does not expose a password input, so the framework deliberately leaves its locator unset.
5. Confirm `salesforce.login.error.xpath` against the observed failed-login state. The default XPath uses the `error` ID referenced by the username input's `aria-describedby` attribute.

Chrome is the default browser. Use `-Dbrowser=edge` for Edge. Selenium Manager resolves the matching driver.

## Run

```powershell
mvn clean test
mvn allure:report
```

Run a specific browser:

```powershell
mvn clean test -Dbrowser=edge
```

Override the environment URL without editing the project:

```powershell
mvn clean test "-Dapplication.url=https://your-test-org.example/login"
```

Allure results are written to `target/allure-results`; generated reports are under `target/site/allure-maven-plugin`.

Tests skip with a reason when authorized credentials or required observed locators are missing. No test submits real credentials by default.
