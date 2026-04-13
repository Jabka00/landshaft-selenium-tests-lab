package ua.landshaft.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ua.landshaft.utils.BasePage;

public class LoginPage extends BasePage {

    private static final By EMAIL_FIELD     = By.cssSelector("input[name='email'], input#field-email, input[type='email']");
    private static final By PASSWORD_FIELD  = By.cssSelector("input[name='password'], input#field-password, input[type='password']");
    private static final By SUBMIT_BTN      = By.cssSelector("button[type='submit'].btn, button#submit-login, form button[type='submit']");
    private static final By FORGOT_PASSWORD = By.cssSelector("a[href*='password-recovery'], .forgot-password a, a[href*='password']");
    private static final By ERROR_BLOCK     = By.cssSelector(".alert.alert-danger, .has-error, .alert-warning, p.help-block");

    private static final By REGISTER_SELECTORS = By.cssSelector(
            "a[data-link-action='display-register-form']," +
            "a[href*='create_account'],a[href*='create-account']," +
            "a[href*='#create-account'],.no-account a," +
            ".new-customer a,.new_customer a," +
            "a[href*='registration'],a[href*='register']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://landshaft.info/uk/my-account");
    }

    public String pageTitle() {
        return driver.getTitle();
    }

    public boolean emailFieldPresent() {
        return isPresent(EMAIL_FIELD);
    }

    public boolean passwordFieldPresent() {
        return isPresent(PASSWORD_FIELD);
    }

    public boolean submitButtonPresent() {
        return isPresent(By.cssSelector("button[type='submit'], #submit-login, form .btn"));
    }

    public boolean forgotPasswordPresent() {
        return isPresent(FORGOT_PASSWORD);
    }

    public boolean registerLinkPresent() {
        if (isPresent(REGISTER_SELECTORS)) return true;
        String src = driver.getPageSource().toLowerCase();
        return src.contains("create-account")
                || src.contains("create_account")
                || src.contains("зареєстр")
                || src.contains("реєстрац")
                || src.contains("registration");
    }

    public void fillEmail(String email) {
        waitVisible(EMAIL_FIELD).clear();
        driver.findElement(EMAIL_FIELD).sendKeys(email);
    }

    public void fillPassword(String password) {
        waitVisible(PASSWORD_FIELD).clear();
        driver.findElement(PASSWORD_FIELD).sendKeys(password);
    }

    public void submit() {
        waitClickable(SUBMIT_BTN).click();
    }

    public void loginWith(String email, String password) {
        fillEmail(email);
        fillPassword(password);
        submit();
    }

    public boolean errorBlockPresent() {
        return isPresent(ERROR_BLOCK);
    }
}
