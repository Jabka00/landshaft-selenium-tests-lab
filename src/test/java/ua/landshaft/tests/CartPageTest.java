package ua.landshaft.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ua.landshaft.pages.CartPage;
import ua.landshaft.utils.BaseTest;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("cart")
@Feature("Shopping Cart")
@DisplayName("Shopping Cart Page Tests")
class CartPageTest extends BaseTest {

    private CartPage cart;

    @BeforeEach
    void openCart() {
        cart = new CartPage(driver);
        cart.open();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-CART-01: Cart page URL contains 'order'")
    void urlContainsOrder() {
        assertThat(cart.currentUrl())
                .as("Cart URL should contain 'order'")
                .contains("order");
    }

    @Test
    @DisplayName("TC-CART-02: Cart page has a non-empty browser title")
    void pageHasTitle() {
        assertThat(cart.pageTitle())
                .as("Cart page should have a non-empty title")
                .isNotBlank();
    }

    @Test
    @DisplayName("TC-CART-03: Cart is empty when no products added")
    void cartIsEmptyWithoutProducts() {
        assertThat(cart.isEmpty() || cart.itemCount() == 0)
                .as("Cart should be empty when visited without adding any products")
                .isTrue();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-CART-04: Cart page is served from landshaft.info domain")
    void pageOnCorrectDomain() {
        assertThat(cart.currentUrl())
                .as("Cart page should be on landshaft.info")
                .contains("landshaft.info");
    }

    @Test
    @DisplayName("TC-CART-05: Cart page URL has no error indicators")
    void urlHasNoErrors() {
        assertThat(cart.currentUrl().toLowerCase())
                .as("Cart URL should not contain error codes")
                .doesNotContain("404")
                .doesNotContain("500")
                .doesNotContain("error");
    }

    @Test
    @DisplayName("TC-CART-06: Cart page displays a heading")
    void headingDisplayed() {
        assertThat(cart.headingText())
                .as("Cart page should show a heading")
                .isNotBlank();
    }

    @Test
    @DisplayName("TC-CART-07: onCartPage() returns true after opening cart")
    void onCartPageReturnsTrue() {
        assertThat(cart.onCartPage())
                .as("onCartPage() should return true when on /uk/order")
                .isTrue();
    }

    @Test
    @DisplayName("TC-CART-08: Cart link in header navigates within landshaft.info")
    void headerCartLinkStaysOnDomain() {
        driver.get("https://landshaft.info/");

        driver.findElements(org.openqa.selenium.By.cssSelector("a[href*='/uk/order']"))
                .stream()
                .findFirst()
                .ifPresent(el -> ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", el));

        assertThat(driver.getCurrentUrl())
                .as("Cart link click should keep browser on landshaft.info")
                .contains("landshaft.info");
    }

    @Test
    @DisplayName("TC-CART-09: Cart page title contains cart or order keyword")
    void titleContainsCartKeyword() {
        assertThat(cart.pageTitle().toLowerCase())
                .as("Cart page title should mention cart or order")
                .containsAnyOf("кошик", "замовлення", "order", "cart", "checkout");
    }

    @Test
    @DisplayName("TC-CART-10: Reloading cart page keeps URL the same")
    void reloadKeepsUrl() {
        String urlBefore = cart.currentUrl();
        driver.navigate().refresh();

        assertThat(driver.getCurrentUrl())
                .as("URL should be the same after reload")
                .isEqualTo(urlBefore);
    }
}
