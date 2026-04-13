package ua.landshaft.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ua.landshaft.utils.BasePage;

public class CartPage extends BasePage {

    private static final By HEADING         = By.cssSelector("h1, .page-header h1");
    private static final By EMPTY_INDICATOR = By.cssSelector(".cart-empty, p.cart-empty, .shopping-cart .alert, .no-items, .alert-warning");
    private static final By CART_ITEMS      = By.cssSelector(".cart-items .cart-item, .cart-summary-items .cart-item, .cart_item, tr.cart_item");
    private static final By CHECKOUT_BTN    = By.cssSelector("a.btn-primary[href*='order'], button.checkout, .checkout .btn, a[href*='checkout']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://landshaft.info/uk/order");
    }

    public String pageTitle() {
        return driver.getTitle();
    }

    public String headingText() {
        try {
            return waitVisible(HEADING).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isEmpty() {
        return isPresent(EMPTY_INDICATOR);
    }

    public int itemCount() {
        return findAll(CART_ITEMS).size();
    }

    public boolean checkoutButtonPresent() {
        return isPresent(CHECKOUT_BTN);
    }

    public boolean onCartPage() {
        return currentUrl().contains("order");
    }
}
