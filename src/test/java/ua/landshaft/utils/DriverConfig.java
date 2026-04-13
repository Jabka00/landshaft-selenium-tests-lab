package ua.landshaft.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public final class DriverConfig {

    public static final String BASE_URL = "https://landshaft.info/";
    public static final Duration IMPLICIT_WAIT = Duration.ofSeconds(15);
    public static final Duration EXPLICIT_WAIT = Duration.ofSeconds(15);
    public static final Duration PAGE_LOAD = Duration.ofSeconds(60);

    private DriverConfig() {}

    public static WebDriver createDriver() {
        ChromeOptions options = buildOptions();
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT);
        driver.manage().timeouts().pageLoadTimeout(PAGE_LOAD);
        driver.manage().window().maximize();
        return driver;
    }

    private static ChromeOptions buildOptions() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments(
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-gpu",
                "--window-size=1920,1080",
                "--lang=uk-UA",
                "--log-level=3"
        );
        return options;
    }
}
