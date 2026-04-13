package ua.landshaft.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ua.landshaft.pages.HomePage;
import ua.landshaft.utils.BaseTest;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("homepage")
@Feature("Home Page")
@DisplayName("Home Page Tests")
class HomePageTest extends BaseTest {

    private HomePage page;

    @BeforeEach
    void openPage() {
        page = new HomePage(driver);
        page.open();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-HP-01: Home page title is not empty")
    void titleIsNotEmpty() {
        assertThat(page.getTitle())
                .as("Page title should not be blank")
                .isNotBlank();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-HP-02: Home page URL points to landshaft.info")
    void urlPointsToLandshaft() {
        assertThat(page.currentUrl())
                .as("URL should contain landshaft.info")
                .contains("landshaft.info");
    }

    @Test
    @DisplayName("TC-HP-03: Page title contains plant or shop related keywords")
    void titleContainsRelevantKeyword() {
        assertThat(page.getTitle().toLowerCase())
                .as("Title should reference plants or the nursery name")
                .containsAnyOf("рослин", "янгол", "розсадник", "landshaft");
    }

    @Test
    @DisplayName("TC-HP-04: Cart link is present in the header")
    void cartLinkIsPresent() {
        assertThat(page.cartLinkExists())
                .as("Cart link should be visible in the header")
                .isTrue();
    }

    @Test
    @DisplayName("TC-HP-05: Login link is present in the header")
    void loginLinkIsPresent() {
        assertThat(page.loginLinkExists())
                .as("Login link should be visible in the header")
                .isTrue();
    }

    @Test
    @DisplayName("TC-HP-06: Language switcher is present on the page")
    void languageSwitcherIsPresent() {
        assertThat(page.languageSwitcherExists())
                .as("Language switcher should be present")
                .isTrue();
    }

    @Test
    @DisplayName("TC-HP-07: At least one product card is rendered on the home page")
    void atLeastOneProductCardExists() {
        assertThat(page.productCardCount())
                .as("Home page should render at least one product card")
                .isGreaterThan(0);
    }

    @Test
    @DisplayName("TC-HP-08: New products section or product cards are visible")
    void newProductsSectionOrCardsAreVisible() {
        assertThat(page.newProductsSectionExists() || page.productCardCount() > 0)
                .as("New-products section or product cards should be present")
                .isTrue();
    }

    @Test
    @DisplayName("TC-HP-09: Clicking catalog link navigates to the catalog")
    void catalogLinkLeadsToCatalog() {
        page.navigateToCatalog();

        assertThat(driver.getCurrentUrl())
                .as("After clicking catalog link, URL should contain catalog slug")
                .containsAnyOf("3-roslyny", "roslyny", "catalog");
    }

    @Test
    @DisplayName("TC-HP-10: Home page URL does not contain error indicators")
    void urlHasNoErrorIndicators() {
        assertThat(page.currentUrl().toLowerCase())
                .as("Home page URL should not contain error codes")
                .doesNotContain("error", "404", "500");
    }
}
