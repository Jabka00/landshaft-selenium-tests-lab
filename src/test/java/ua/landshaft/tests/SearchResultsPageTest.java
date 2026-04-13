package ua.landshaft.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ua.landshaft.pages.SearchResultsPage;
import ua.landshaft.utils.BaseTest;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("search")
@Feature("Search")
@DisplayName("Search Results Page Tests")
class SearchResultsPageTest extends BaseTest {

    private SearchResultsPage searchFor(String query) {
        SearchResultsPage page = new SearchResultsPage(driver);
        page.navigateTo(query);
        return page;
    }

    @Test
    @Story("URL reflects query")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-SRCH-01: URL contains search parameter after navigation")
    void urlContainsSearchParam() {
        SearchResultsPage page = searchFor("ялівець");

        assertThat(page.currentUrl())
                .as("URL should contain the search query parameter")
                .containsAnyOf("search_query", "search", "s=");
    }

    @Test
    @Story("Page title")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-SRCH-02: Search results page has a non-empty title")
    void pageHasTitle() {
        SearchResultsPage page = searchFor("ялівець");

        assertThat(page.pageTitle())
                .as("Search results page should have a non-empty browser title")
                .isNotBlank();
    }

    @Test
    @Story("Domain validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-SRCH-03: Search results page is served from landshaft.info")
    void pageOnCorrectDomain() {
        SearchResultsPage page = searchFor("яблуня");

        assertThat(page.currentUrl())
                .as("Search results should stay on landshaft.info")
                .contains("landshaft.info");
    }

    @Test
    @Story("No error in URL")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC-SRCH-04: Search page URL has no error indicators")
    void urlHasNoErrors() {
        SearchResultsPage page = searchFor("хвойні");

        assertThat(page.currentUrl().toLowerCase())
                .as("Search URL should not contain error codes")
                .doesNotContain("404")
                .doesNotContain("500")
                .doesNotContain("error");
    }

    @Test
    @Story("Heading visible")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC-SRCH-05: Search results page has a visible heading")
    void pageHasHeading() {
        SearchResultsPage page = searchFor("ялівець");

        assertThat(page.headingText())
                .as("Search results page should display a visible heading")
                .isNotBlank();
    }

    @Test
    @Story("Juniper search")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-SRCH-06: Searching 'ялівець' returns at least one result")
    void juniperSearchReturnsResults() {
        SearchResultsPage page = searchFor("ялівець");

        assertThat(page.resultCount())
                .as("Search for 'ялівець' should return at least 1 product")
                .isGreaterThan(0);
    }

    @Test
    @Story("Rose search")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC-SRCH-07: Searching 'троянда' returns at least one result")
    void roseSearchReturnsResults() {
        SearchResultsPage page = searchFor("троянда");

        assertThat(page.resultCount())
                .as("Search for 'троянда' should return at least 1 product")
                .isGreaterThan(0);
    }

    @Test
    @Story("First result name")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC-SRCH-08: First result card has a non-blank product name")
    void firstResultHasName() {
        SearchResultsPage page = searchFor("ялівець");

        assertThat(page.firstResultName())
                .as("First product card should show a product name")
                .isNotBlank();
    }

    @Test
    @Story("Click result")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC-SRCH-09: Clicking the first result opens a product page")
    void clickingFirstResultOpensProduct() {
        SearchResultsPage page = searchFor("ялівець");

        assertThat(page.resultCount())
                .as("Need at least 1 result before clicking")
                .isGreaterThan(0);

        page.clickFirstResult();

        assertThat(driver.getCurrentUrl())
                .as("Clicking a result should open a product page on landshaft.info")
                .contains("landshaft.info");
    }

    @Test
    @Story("Query preserved in URL")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC-SRCH-10: Submitted search term is preserved in the results URL")
    void queryPreservedInUrl() {
        String term = "yalivets_test_query";
        SearchResultsPage page = searchFor(term);

        assertThat(page.currentUrl())
                .as("Search term should be visible in the results URL")
                .contains(term);
    }
}
