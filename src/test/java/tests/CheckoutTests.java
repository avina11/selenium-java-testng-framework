package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

/**
 * Shopping cart and checkout tests.
 * Every test starts already logged in as standard_user.
 */
public class CheckoutTests extends BaseTest {

    private static final String PRODUCT = "Sauce Labs Backpack";

    private InventoryPage inventoryPage;

    /**
     * TestNG always runs the parent class's @BeforeMethod (BaseTest.setUp) first,
     * so the browser is already open here. This logs in so each test starts on the products page.
     */
    @BeforeMethod(alwaysRun = true)
    public void loginBeforeTest() {
        new LoginPage(driver).open(BASE_URL).login("standard_user", "secret_sauce");
        inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(inventoryPage.getTitle(), "Products", "Login before test failed");
    }

    @Test(description = "A product can be added to the cart and appears in it")
    public void addItemToCart() {
        inventoryPage.addItemToCart(PRODUCT);
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1", "Cart badge should show 1");

        CartPage cartPage = inventoryPage.goToCart();
        Assert.assertEquals(cartPage.getTitle(), "Your Cart");
        Assert.assertTrue(cartPage.getItemNames().contains(PRODUCT),
                PRODUCT + " was not found in the cart");
    }

    @Test(description = "Full checkout flow: add item, enter details, finish order")
    public void completeCheckoutEndToEnd() {
        inventoryPage.addItemToCart(PRODUCT);

        CartPage cartPage = inventoryPage.goToCart();
        CheckoutPage checkoutPage = cartPage.clickCheckout();

        checkoutPage.enterCustomerInformation("Abhina", "Bhusal", "44600");
        checkoutPage.clickContinue();

        Assert.assertEquals(checkoutPage.getFirstOverviewItemName(), PRODUCT,
                "Overview page shows the wrong product");

        checkoutPage.clickFinish();
        Assert.assertEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!");
    }
}
