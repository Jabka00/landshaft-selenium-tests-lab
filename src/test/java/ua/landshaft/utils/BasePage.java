package ua.landshaft.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, DriverConfig.EXPLICIT_WAIT);
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected boolean isPresent(By locator) {
        suppressImplicitWait();
        try {
            return !driver.findElements(locator).isEmpty();
        } finally {
            restoreImplicitWait();
        }
    }

    protected List<WebElement> findAll(By locator) {
        suppressImplicitWait();
        try {
            return driver.findElements(locator);
        } finally {
            restoreImplicitWait();
        }
    }

    protected List<WebElement> findFirstNonEmpty(List<By> locators) {
        suppressImplicitWait();
        try {
            for (By locator : locators) {
                List<WebElement> found = driver.findElements(locator);
                if (!found.isEmpty()) return found;
            }
            return Collections.emptyList();
        } finally {
            restoreImplicitWait();
        }
    }

    protected void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected String getBrowserTitle() {
        try {
            wait.until(d -> d.getTitle() != null && !d.getTitle().isBlank());
        } catch (Exception ignored) {
        }
        return driver.getTitle();
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }

    private void suppressImplicitWait() {
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
    }

    private void restoreImplicitWait() {
        driver.manage().timeouts().implicitlyWait(DriverConfig.IMPLICIT_WAIT);
    }
}
