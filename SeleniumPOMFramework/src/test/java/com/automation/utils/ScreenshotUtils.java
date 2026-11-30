package com.automation.utils;

import com.automation.exceptions.FrameworkException;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class ScreenshotUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(ScreenshotUtils.class);

    private ScreenshotUtils() {
    }

    public static void captureFailure(WebDriver driver, String testName) {
        if (!(driver instanceof TakesScreenshot screenshotDriver)) {
            LOGGER.warn("Screenshot unavailable for failed test {} because the driver does not support screenshots.", testName);
            return;
        }
        try {
            byte[] screenshot = screenshotDriver.getScreenshotAs(OutputType.BYTES);
            Path directory = Paths.get("target", "screenshots");
            Files.createDirectories(directory);
            Path output = directory.resolve(sanitize(testName) + ".png");
            Files.write(output, screenshot);
            Allure.addAttachment("Failure screenshot", "image/png", new ByteArrayInputStream(screenshot), ".png");
            LOGGER.info("Captured failure screenshot for {} at {}", testName, output);
        } catch (WebDriverException | IOException exception) {
            LOGGER.error("Unable to capture failure screenshot for {}.", testName, exception);
        }
    }

    private static String sanitize(String name) {
        String safeName = name.replaceAll("[^A-Za-z0-9._-]", "_");
        if (safeName.isBlank()) {
            throw new FrameworkException("Test name must not be blank when creating a screenshot.");
        }
        return safeName;
    }
}
