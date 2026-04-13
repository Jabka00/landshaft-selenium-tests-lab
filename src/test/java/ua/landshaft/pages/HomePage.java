package ua.landshaft.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import ua.landshaft.utils.BasePage;
import ua.landshaft.utils.DriverConfig;

import java.util.List;

public class HomePage extends BasePage {

    private static final By CATALOG_LINK    = By.cssSelector("a[href*='/uk/3-roslyny']");
    private static final By LOGIN_LINK      = By.cssSelector("a[href*='/uk/my-account']");
    private static final By CART_LINK       = By.cssSelector("a[href*='/uk/order']");
    private static final By NEW_PRODUCTS    = By.cssSelector(".new-products, #new-products, [id*='new_product']");
    private static final By LANG_SWITCHER   = By.cssSelector("a[href*='/ru/'], .language-selector, #language-selector");
    private static final By SEARCH_INPUT    = By.cssSelector(
            "input[type='text'][name='s'], input#search_query_top, " +
            "input.search-query, input[placeholder*='пошук'], input[placeholder*='Пошук']");

    private static final List<By> PRODUCT_CARD_LOCATORS = List.of(
            By.cssSelector("article.product-miniature"),
            By.cssSelector(".product-miniature"),
            By.cssSelector(".js-product"),
            By.cssSelector("li.ajax_block_product"),
            By.cssSelector(".ajax_block_product"),
            By.cssSelector(".product-container"),
            By.cssSelector(".product_list > li"),
            By.cssSelector(".products-grid li"),
            By.cssSelector("li.product"),
            By.cssSelector(".product-item")
    );

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(DriverConfig.BASE_URL);
    }

    public String getTitle() {
        return getBrowserTitle();
    }

    public void navigateToCatalog() {
        waitClickable(CATALOG_LINK).click();
    }

    public CatalogPage openCatalog() {
        navigateToCatalog();
        return new CatalogPage(driver);
    }

    public LoginPage openLoginPage() {
        waitClickable(LOGIN_LINK).click();
        return new LoginPage(driver);
    }

    public CartPage openCartPage() {
        waitClickable(CART_LINK).click();
        return new CartPage(driver);
    }

    public SearchResultsPage submitSearch(String query) {
        WebElement input = waitVisible(SEARCH_INPUT);
        input.clear();
        input.sendKeys(query);
        input.submit();
        return new SearchResultsPage(driver);
    }

    public List<WebElement> getProductCards() {
        return findFirstNonEmpty(PRODUCT_CARD_LOCATORS);
    }

    public int productCardCount() {
        return getProductCards().size();
    }

    public boolean newProductsSectionExists() {
        return isPresent(NEW_PRODUCTS);
    }

    public boolean cartLinkExists() {
        return isPresent(CART_LINK);
    }

    public boolean loginLinkExists() {
        return isPresent(LOGIN_LINK);
    }

    public boolean languageSwitcherExists() {
        return isPresent(LANG_SWITCHER);
    }
}
