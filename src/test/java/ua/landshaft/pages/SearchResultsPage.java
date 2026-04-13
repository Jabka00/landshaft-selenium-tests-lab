package ua.landshaft.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import ua.landshaft.utils.BasePage;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class SearchResultsPage extends BasePage {

    private static final String SEARCH_BASE =
            "https://landshaft.info/uk/search?controller=search&orderby=position&orderway=desc&search_query=";

    private static final By HEADING         = By.cssSelector("h1.page-heading, #center_column h1, .page-title, h1");
    private static final By NO_RESULTS_MSG  = By.cssSelector(
            ".alert.alert-warning, p.warning_query_not_found, " +
            ".alert-warning, .alert-info, .no-products, p.no-matches");

    private static final List<By> RESULT_LOCATORS = List.of(
            By.cssSelector("li.ajax_block_product"),
            By.cssSelector("ul#product_list li"),
            By.cssSelector(".ajax_block_product"),
            By.cssSelector(".product-container"),
            By.cssSelector("article.product-miniature"),
            By.cssSelector(".product-miniature"),
            By.cssSelector(".js-product"),
            By.cssSelector(".products-grid li")
    );

    private static final List<By> PRODUCT_NAME_LOCATORS = List.of(
            By.cssSelector(".product-name a"),
            By.cssSelector(".product-name"),
            By.cssSelector("h5.product-name a"),
            By.cssSelector(".product-title a"),
            By.cssSelector(".product-title"),
            By.cssSelector("h2 a"),
            By.cssSelector("a.product-thumbnail")
    );

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo(String query) {
        driver.get(SEARCH_BASE + URLEncoder.encode(query, StandardCharsets.UTF_8));
    }

    public String headingText() {
        try {
            return waitVisible(HEADING).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public String pageTitle() {
        return getBrowserTitle();
    }

    public List<WebElement> results() {
        return findFirstNonEmpty(RESULT_LOCATORS);
    }

    public int resultCount() {
        return results().size();
    }

    public boolean hasResults() {
        return resultCount() > 0;
    }

    public String firstResultName() {
        List<WebElement> items = results();
        if (items.isEmpty()) return "";
        WebElement first = items.get(0);
        for (By locator : PRODUCT_NAME_LOCATORS) {
            List<WebElement> candidates = first.findElements(locator);
            if (!candidates.isEmpty()) {
                String text = candidates.get(0).getText().trim();
                if (!text.isEmpty()) return text;
                String title = candidates.get(0).getAttribute("title");
                if (title != null && !title.isBlank()) return title.trim();
            }
        }
        return first.getText().trim();
    }

    public ProductPage clickFirstResult() {
        List<WebElement> items = results();
        if (items.isEmpty()) throw new IllegalStateException("No search results on page");
        for (By locator : List.of(
                By.cssSelector("a.product-thumbnail"),
                By.cssSelector(".product-name a"),
                By.cssSelector("h5 a"),
                By.cssSelector("a"))) {
            List<WebElement> links = items.get(0).findElements(locator);
            if (!links.isEmpty()) {
                links.get(0).click();
                return new ProductPage(driver);
            }
        }
        throw new IllegalStateException("No clickable link found in first search result");
    }

    public boolean noResultsMessagePresent() {
        return isPresent(NO_RESULTS_MSG);
    }
}
