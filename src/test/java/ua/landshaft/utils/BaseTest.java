package ua.landshaft.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseTest {

    protected WebDriver driver;

    @RegisterExtension
    final TestWatcher failureWatcher = new TestWatcher() {
        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            captureScreenshot(context.getDisplayName());
        }
    };

    @BeforeAll
    void initDriver() {
        WebDriverManager.chromedriver().setup();
        driver = DriverConfig.createDriver();
    }

    @BeforeEach
    void clearState() {
        if (driver != null && !"data:,".equals(driver.getCurrentUrl())) {
            driver.get("about:blank");
        }
    }

    @AfterAll
    void shutdownDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    private void captureScreenshot(String testName) {
        if (!(driver instanceof TakesScreenshot ts)) return;
        try {
            byte[] bytes = ts.getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Screenshot — " + testName, "image/png",
                    new ByteArrayInputStream(bytes), "png");

            String safe = testName.replaceAll("[^a-zA-Z0-9_\\-]", "_");
            safe = safe.substring(0, Math.min(80, safe.length()));
            Path dir = Paths.get("target", "screenshots");
            Files.createDirectories(dir);
            Files.write(dir.resolve(safe + "_" + System.currentTimeMillis() + ".png"), bytes);
        } catch (Exception ignored) {
        }
    }
}
