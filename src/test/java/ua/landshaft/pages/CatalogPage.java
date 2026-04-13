package ua.landshaft.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import ua.landshaft.utils.BasePage;

import java.util.List;

public class CatalogPage extends BasePage {

    private static final By HEADING     = By.cssSelector("h1");
    private static final By PAGINATION  = By.cssSelector(".pagination, .page-list, nav.pagination");
    private static final By FILTERS     = By.cssSelector(".facets, #search_filters, aside.left-column");

    private static final List<By> PRODUCT_LOCATORS = List.of(
            By.cssSelector("a.product_img_link"),
            By.cssSelector("li.ajax_block_product"),
            By.cssSelector(".ajax_block_product"),
            By.cssSelector(".product-container"),
            By.cssSelector(".product_list li"),
            By.cssSelector("article.product-miniature"),
            By.cssSelector(".product-miniature"),
            By.cssSelector(".js-product"),
            By.cssSelector(".products-grid li"),
            By.cssSelector("li.product"),
            By.cssSelector(".product-item"),
            By.cssSelector("[id*='product_list'] li")
    );

    private static final By NAME_SELECTOR = By.cssSelector(
            ".product-name, .product-name a, h5.product-name a, " +
            ".product-title, .product-title a, [itemprop='name'], " +
            ".product_list .product-name");

    private static final By PRICE_SELECTOR = By.cssSelector(
            ".price.product-price, .content_price .price, " +
            ".product-price, span[itemprop='price'], " +
            ".current-price span, span.price, .price");

    public CatalogPage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
    }

    public String heading() {
        return waitVisible(HEADING).getText();
    }

    public List<WebElement> products() {
        return findFirstNonEmpty(PRODUCT_LOCATORS);
    }

    public int productCount() {
        int count = products().size();
        if (count > 0) return count;
        try {
            Object result = ((JavascriptExecutor) driver).executeScript(
                    "return Math.max(" +
                    "  document.querySelectorAll('a.product_img_link," +
                    "    article[class*=\"product\"],li.ajax_block_product," +
                    "    .product-container').length," +
                    "  document.querySelectorAll('h5.product-name,a.product-name," +
                    "    .product-name,.product_name').length" +
                    ");");
            return result != null ? ((Long) result).intValue() : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean productsShowNameAndPrice() {
        return isPresent(NAME_SELECTOR) && isPresent(PRICE_SELECTOR);
    }

    public boolean paginationPresent() {
        return isPresent(PAGINATION);
    }

    public boolean filtersPanelPresent() {
        return isPresent(FILTERS);
    }

    public ProductPage openFirstProduct() {
        List<WebElement> items = products();
        if (!items.isEmpty()) {
            items.get(0).findElement(
                    By.cssSelector("a.product-thumbnail, h2 a, .product-title a, a")).click();
        }
        return new ProductPage(driver);
    }
}
