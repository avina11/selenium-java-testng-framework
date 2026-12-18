package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for the checkout steps:
 * Step 1 (your information) -> Step 2 (overview) -> Complete (thank-you page).
 */
public class CheckoutPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Step 1: customer information form
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");

    // Step 2: order overview
    private final By finishButton = By.id("finish");
    private final By overviewItemNames = By.className("inventory_item_name");

    // Final page
    private final By confirmationHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Fills in the customer information form. */
    public void enterCustomerInformation(String firstName, String lastName, String postalCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    /** Clicks Continue to go to the order overview. */
    public void clickContinue() {
        driver.findElement(continueButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(finishButton));
    }

    /** Returns the name of the first product listed on the overview page. */
    public String getFirstOverviewItemName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(overviewItemNames)).getText();
    }

    /** Clicks Finish to place the order. */
    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }

    /** Returns the thank-you message, for example "Thank you for your order!". */
    public String getConfirmationMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationHeader)).getText();
    }
}
