package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

/**
 * Login feature tests: one positive test and three negative tests.
 */
public class LoginTests extends BaseTest {

    private static final String VALID_USER = "standard_user";
    private static final String VALID_PASSWORD = "secret_sauce";

    @Test(description = "A valid user can log in and sees the products page")
    public void validLoginShowsProductsPage() {
        LoginPage loginPage = new LoginPage(driver).open(BASE_URL);
        loginPage.login(VALID_USER, VALID_PASSWORD);

        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(inventoryPage.getTitle(), "Products", "Products page title is wrong");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "User was not redirected to the inventory page");
        Assert.assertEquals(inventoryPage.getProductCount(), 6, "Expected 6 products on the page");
    }

    @Test(description = "Login fails with a wrong password")
    public void wrongPasswordShowsError() {
        LoginPage loginPage = new LoginPage(driver).open(BASE_URL);
        loginPage.login(VALID_USER, "wrong_password");

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(description = "A locked out user cannot log in")
    public void lockedOutUserShowsError() {
        LoginPage loginPage = new LoginPage(driver).open(BASE_URL);
        loginPage.login("locked_out_user", VALID_PASSWORD);

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out.");
    }

    @Test(description = "Login fails when the username is empty")
    public void emptyUsernameShowsError() {
        LoginPage loginPage = new LoginPage(driver).open(BASE_URL);
        loginPage.login("", VALID_PASSWORD);

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username is required");
    }
}
