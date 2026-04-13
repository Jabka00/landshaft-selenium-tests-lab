package ua.landshaft.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ua.landshaft.pages.CatalogPage;
import ua.landshaft.utils.BaseTest;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("catalog")
@Feature("Catalog")
@DisplayName("Catalog Page Tests")
class CatalogPageTest extends BaseTest {

    private static final String SHOP = "https://landshaft.info";

    private CatalogPage openCategory(String path) {
        CatalogPage page = new CatalogPage(driver);
        page.open(SHOP + path);
        return page;
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-CAT-01: Catalog root page has a visible h1 heading")
    void catalogRootHasHeading() {
        CatalogPage page = openCategory("/uk/3-roslyny");

        assertThat(page.heading())
                .as("Catalog page h1 should not be blank")
                .isNotBlank();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-CAT-02: Catalog root page lists at least one product")
    void catalogRootListsProducts() {
        CatalogPage page = openCategory("/uk/3-roslyny");

        assertThat(page.productCount())
                .as("Catalog page should list at least one product")
                .isGreaterThan(0);
    }

    @Test
    @DisplayName("TC-CAT-03: Conifer category page loads with products")
    void coniferCategoryHasProducts() {
        CatalogPage page = openCategory("/uk/42-conifers");

        assertThat(driver.getCurrentUrl()).contains("conifers");
        assertThat(page.productCount())
                .as("Conifer category should list products")
                .isGreaterThan(0);
    }

    @Test
    @DisplayName("TC-CAT-04: Deciduous trees category page loads with products")
    void deciduousTreesHasProducts() {
        CatalogPage page = openCategory("/uk/55-trees");

        assertThat(driver.getCurrentUrl()).contains("trees");
        assertThat(page.productCount())
                .as("Deciduous trees category should list products")
                .isGreaterThan(0);
    }

    @Test
    @DisplayName("TC-CAT-05: Herbs / perennials category page loads with products")
    void herbsHasProducts() {
        CatalogPage page = openCategory("/uk/48-herbs");

        assertThat(driver.getCurrentUrl()).contains("herbs");
        assertThat(page.productCount())
                .as("Herbs category should list products")
                .isGreaterThan(0);
    }

    @Test
    @DisplayName("TC-CAT-06: Fruits and berries category page loads with products")
    void fruitsHasProducts() {
        CatalogPage page = openCategory("/uk/44-fruits");

        assertThat(driver.getCurrentUrl()).contains("fruits");
        assertThat(page.productCount())
                .as("Fruits category should list products")
                .isGreaterThan(0);
    }

    @Test
    @DisplayName("TC-CAT-07: Climbers category page loads with products")
    void climbersHasProducts() {
        CatalogPage page = openCategory("/uk/11-climbers");

        assertThat(driver.getCurrentUrl()).contains("climbers");
        assertThat(page.productCount())
                .as("Climbers category should list products")
                .isGreaterThan(0);
    }

    @Test
    @DisplayName("TC-CAT-08: New products page lists at least one item")
    void newProductsPageListsItems() {
        CatalogPage page = openCategory("/uk/new-products");

        assertThat(page.productCount())
                .as("New-products page should show at least one item")
                .isGreaterThan(0);
    }

    @Test
    @DisplayName("TC-CAT-09: Sales page URL is correct")
    void salesPageUrlIsCorrect() {
        openCategory("/uk/357-znizhki-ta-akciyi");

        assertThat(driver.getCurrentUrl())
                .as("URL should point to the discounts page")
                .contains("znizhki");
    }

    @Test
    @DisplayName("TC-CAT-10: Product cards display name and price")
    void productCardsShowNameAndPrice() {
        CatalogPage page = openCategory("/uk/3-roslyny");

        assertThat(page.productsShowNameAndPrice())
                .as("Product cards should show both name and price")
                .isTrue();
    }
}
