package ua.landshaft.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ua.landshaft.pages.LoginPage;
import ua.landshaft.utils.BaseTest;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("login")
@Feature("Authentication")
@DisplayName("Login Page Tests")
class LoginPageTest extends BaseTest {

    private LoginPage page;

    @BeforeEach
    void openPage() {
        page = new LoginPage(driver);
        page.open();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-LOGIN-01: Login page has a non-empty browser title")
    void loginPageHasTitle() {
        assertThat(page.pageTitle())
                .as("Login page should have a non-empty title")
                .isNotBlank();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-LOGIN-02: Login page URL contains 'my-account'")
    void loginPageUrlContainsMyAccount() {
        assertThat(page.currentUrl())
                .as("Login URL should contain 'my-account'")
                .contains("my-account");
    }

    @Test
    @DisplayName("TC-LOGIN-03: Email input field is present")
    void emailFieldPresent() {
        assertThat(page.emailFieldPresent())
                .as("Email input field should be visible")
                .isTrue();
    }

    @Test
    @DisplayName("TC-LOGIN-04: Password input field is present")
    void passwordFieldPresent() {
        assertThat(page.passwordFieldPresent())
                .as("Password input field should be visible")
                .isTrue();
    }

    @Test
    @DisplayName("TC-LOGIN-05: Submit button is present")
    void submitButtonPresent() {
        assertThat(page.submitButtonPresent())
                .as("Submit button should be present")
                .isTrue();
    }

    @Test
    @DisplayName("TC-LOGIN-06: Forgot password link is present")
    void forgotPasswordPresent() {
        assertThat(page.forgotPasswordPresent())
                .as("Forgot password link should be present")
                .isTrue();
    }

    @Test
    @DisplayName("TC-LOGIN-07: Register link is present")
    void registerLinkPresent() {
        assertThat(page.registerLinkPresent())
                .as("Register / create account link should be present")
                .isTrue();
    }

    @Test
    @DisplayName("TC-LOGIN-08: Submitting empty form keeps user on account page")
    void emptySubmitStaysOnLoginPage() {
        page.submit();

        assertThat(page.currentUrl())
                .as("After empty submit URL should stay on account or authentication page")
                .containsAnyOf("my-account", "authentication");
    }

    @Test
    @DisplayName("TC-LOGIN-09: Invalid credentials show error or keep user on login page")
    void invalidCredentialsShowErrorOrStay() {
        page.loginWith("invalid_user_test@example.invalid", "WrongPassword123!");

        boolean staysOnPage = page.currentUrl().contains("my-account");
        boolean hasError    = page.errorBlockPresent();

        assertThat(staysOnPage || hasError)
                .as("Invalid login should produce an error or keep user on login page")
                .isTrue();
    }

    @Test
    @DisplayName("TC-LOGIN-10: Login page is served from landshaft.info")
    void loginPageOnCorrectDomain() {
        assertThat(page.currentUrl())
                .as("Login page should be on landshaft.info domain")
                .contains("landshaft.info");
    }
}
