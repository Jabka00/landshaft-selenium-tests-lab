package ua.landshaft.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import ua.landshaft.utils.BasePage;

import java.util.List;

public class ProductPage extends BasePage {

    private static final By TITLE       = By.cssSelector("h1.h1, h1.page-title, h1");
    private static final By BREADCRUMB  = By.cssSelector(
            "div.breadcrumb a, div.breadcrumb b, div.breadcrumb span, " +
            ".breadcrumb li, ol.breadcrumb li");

    private static final List<By> PRICE_LOCATORS = List.of(
            By.cssSelector(".our_price_display"),
            By.cssSelector(".product-price"),
            By.cssSelector("span.price"),
            By.cssSelector(".current-price span"),
            By.cssSelector(".price")
    );

    private static final List<By> ADD_TO_CART_LOCATORS = List.of(
            By.cssSelector("a.ajax_add_to_cart_button"),
            By.cssSelector("a.exclusive"),
            By.cssSelector("button[data-button-action='add-to-cart']")
    );

    private static final List<By> IMAGE_LOCATORS = List.of(
            By.cssSelector("img#bigpic"),
            By.cssSelector(".product-cover img"),
            By.cssSelector("img[itemprop='image']")
    );

    private static final List<By> DESCRIPTION_LOCATORS = List.of(
            By.cssSelector("#idTab1"),
            By.cssSelector(".product-description"),
            By.cssSelector("#product-description-short"),
            By.cssSelector(".rte"),
            By.cssSelector("#short_description_content")
    );

    private static final List<By> AVAILABILITY_LOCATORS = List.of(
            By.cssSelector("#availability_value"),
            By.cssSelector(".product-availability"),
            By.cssSelector(".availability"),
            By.cssSelector("span.availability")
    );

    private static final List<By> GALLERY_LOCATORS = List.of(
            By.cssSelector("img#bigpic"),
            By.cssSelector("#views_product_main img"),
            By.cssSelector(".slick-list"),
            By.cssSelector(".product-images"),
            By.cssSelector(".product-thumbs"),
            By.cssSelector(".images-container")
    );

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
    }

    public String title() {
        return getBrowserTitle();
    }

    public String productName() {
        return waitVisible(TITLE).getText().trim();
    }

    public boolean priceVisible() {
        return findFirstNonEmpty(PRICE_LOCATORS).stream()
                .anyMatch(el -> !el.getText().isBlank());
    }

    public boolean addToCartPresent() {
        return !findFirstNonEmpty(ADD_TO_CART_LOCATORS).isEmpty();
    }

    public boolean mainImagePresent() {
        return !findFirstNonEmpty(IMAGE_LOCATORS).isEmpty();
    }

    public boolean descriptionPresent() {
        return !findFirstNonEmpty(DESCRIPTION_LOCATORS).isEmpty();
    }

    public int breadcrumbCount() {
        return findAll(BREADCRUMB).size();
    }

    public String availabilityText() {
        for (By locator : AVAILABILITY_LOCATORS) {
            for (WebElement el : findAll(locator)) {
                String text = el.getText().trim();
                if (!text.isEmpty()) return text;
            }
        }
        return "";
    }

    public boolean galleryPresent() {
        return !findFirstNonEmpty(GALLERY_LOCATORS).isEmpty();
    }
}
