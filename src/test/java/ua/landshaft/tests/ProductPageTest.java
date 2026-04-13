package ua.landshaft.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ua.landshaft.pages.ProductPage;
import ua.landshaft.utils.BaseTest;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("product")
@Feature("Product Detail")
@DisplayName("Product Detail Page Tests")
class ProductPageTest extends BaseTest {

    private static final String JUNIPER_URL =
            "https://landshaft.info/uk/yalivec/681-juniperus-horizontalis-blue-chip";
    private static final String ASTILBE_URL =
            "https://landshaft.info/uk/astilbe/2122-astilbe-arendsii-astary-red";

    private ProductPage page;

    @BeforeEach
    void openJuniperProduct() {
        page = new ProductPage(driver);
        page.open(JUNIPER_URL);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-PROD-01: Product page has a non-empty browser title")
    void pageHasTitle() {
        assertThat(page.title())
                .as("Product page should have a non-empty browser title")
                .isNotBlank();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-PROD-02: Product name h1 is visible")
    void productNameVisible() {
        assertThat(page.productName())
                .as("Product h1 should be visible and non-empty")
                .isNotBlank();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-PROD-03: Product price is visible")
    void productPriceVisible() {
        assertThat(page.priceVisible())
                .as("Price element should be present")
                .isTrue();
    }

    @Test
    @DisplayName("TC-PROD-04: Add-to-cart button or stock block is present")
    void purchaseActionPresent() {
        boolean hasButton    = page.addToCartPresent();
        boolean hasStockBlock = !driver.findElements(
                org.openqa.selenium.By.cssSelector(
                        ".product-availability, .product-add-to-cart, " +
                        "#add-to-cart-or-refresh, .availability, [class*='stock']")).isEmpty();

        assertThat(hasButton || hasStockBlock)
                .as("Add-to-cart button or availability block should be present")
                .isTrue();
    }

    @Test
    @DisplayName("TC-PROD-05: Main product image is present")
    void mainImagePresent() {
        assertThat(page.mainImagePresent())
                .as("Main product image should be displayed")
                .isTrue();
    }

    @Test
    @DisplayName("TC-PROD-06: Descriptive content block is present")
    void descriptionPresent() {
        boolean hasDesc       = page.descriptionPresent();
        boolean hasAnyContent = !driver.findElements(
                org.openqa.selenium.By.cssSelector(
                        ".page-content, .tabs, .product-tabs, #description, " +
                        ".product-description, .panel-body, article, .product-information")).isEmpty();

        assertThat(hasDesc || hasAnyContent)
                .as("Product page should have some descriptive or content section")
                .isTrue();
    }

    @Test
    @DisplayName("TC-PROD-07: Breadcrumb has at least 2 items")
    void breadcrumbHasAtLeastTwoItems() {
        assertThat(page.breadcrumbCount())
                .as("Breadcrumb should show at least 2 items")
                .isGreaterThanOrEqualTo(2);
    }

    @Test
    @DisplayName("TC-PROD-08: Availability info or purchase section is present")
    void availabilityIndicatorPresent() {
        boolean hasText  = !page.availabilityText().isEmpty();
        boolean hasBlock = !driver.findElements(
                org.openqa.selenium.By.cssSelector(
                        ".product-availability, .availability, #add-to-cart-or-refresh, " +
                        ".product-add-to-cart, [class*='stock'], .add-to-cart")).isEmpty();

        assertThat(hasText || hasBlock)
                .as("Product page should expose availability info or purchase section")
                .isTrue();
    }

    @Test
    @DisplayName("TC-PROD-09: Product gallery or image thumbnails container exists")
    void galleryExists() {
        assertThat(page.galleryPresent())
                .as("Product gallery or thumbnails container should be present")
                .isTrue();
    }

    @Test
    @DisplayName("TC-PROD-10: Second product page loads with title and price")
    void secondProductLoads() {
        page.open(ASTILBE_URL);

        assertThat(page.productName())
                .as("Astilbe product title should not be empty")
                .isNotBlank();
        assertThat(page.priceVisible())
                .as("Astilbe product price should be visible")
                .isTrue();
    }
}
