package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object for the products page (shown after a successful login).
 */
public class InventoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By pageTitle = By.className("title");
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By inventoryItems = By.className("inventory_item");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Returns the page heading, for example "Products". */
    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    /** Returns how many products are shown on the page. */
    public int getProductCount() {
        List<?> items = driver.findElements(inventoryItems);
        return items.size();
    }

    /**
     * Clicks "Add to cart" for the product with the given name.
     * The button id on the site follows the pattern: add-to-cart-sauce-labs-backpack
     */
    public void addItemToCart(String productName) {
        String id = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
        wait.until(ExpectedConditions.elementToBeClickable(By.id(id))).click();
    }

    /** Returns the number on the cart icon, or "0" if the badge is not shown. */
    public String getCartBadgeCount() {
        List<?> badges = driver.findElements(cartBadge);
        if (badges.isEmpty()) {
            return "0";
        }
        return driver.findElement(cartBadge).getText();
    }

    /** Opens the shopping cart. */
    public CartPage goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
        return new CartPage(driver);
    }
}
