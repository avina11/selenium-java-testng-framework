# selenium-java-testng-framework

A UI test automation framework built with **Selenium 4, Java 17, TestNG and Maven**, using the **Page Object Model (POM)** design pattern. It tests the public practice website [SauceDemo](https://www.saucedemo.com).

**Author:** Abhina Bhusal - QA Engineer

## What is tested

Target site: https://www.saucedemo.com (public practice site, user `standard_user` / `secret_sauce`)

| Area | Test | What it checks |
|------|------|----------------|
| Login | Valid login | User reaches the Products page (title, URL, 6 products) |
| Login | Wrong password | Correct error message is shown |
| Login | Locked out user | `locked_out_user` is blocked with the correct message |
| Login | Empty username | "Username is required" error is shown |
| Cart | Add item to cart | Cart badge shows 1 and the item appears in the cart |
| Checkout | End-to-end checkout | Add item, enter details, review order, finish, see "Thank you for your order!" |

## Tech stack

- Java 17
- Selenium WebDriver 4 (Chrome; the driver is downloaded automatically by Selenium Manager)
- TestNG 7
- Maven (Surefire plugin runs `testng.xml`)
- Page Object Model

## Project structure

```
selenium-java-testng-framework
├── pom.xml                      # Maven dependencies and Surefire setup
├── testng.xml                   # Test suite definition
├── .gitignore
├── README.md
└── src/test/java
    ├── base
    │   └── BaseTest.java        # Chrome setup/teardown, headless option, screenshot on failure
    ├── pages
    │   ├── LoginPage.java       # Login page locators and actions
    │   ├── InventoryPage.java   # Products page
    │   ├── CartPage.java        # Shopping cart page
    │   └── CheckoutPage.java    # Checkout steps and confirmation
    └── tests
        ├── LoginTests.java      # 4 login tests
        └── CheckoutTests.java   # add-to-cart and end-to-end checkout tests
```

## How to run

**Requirements:** JDK 17, Maven 3.8+, Google Chrome (recent version), internet access.

```bash
# Clone the project
git clone https://github.com/<your-username>/selenium-java-testng-framework.git
cd selenium-java-testng-framework

# Run all tests (Chrome window opens)
mvn clean test

# Run without opening a browser window (headless)
mvn clean test -Dheadless=true
```

Test reports are created in `target/surefire-reports`. When a test fails, a screenshot is saved in `target/screenshots`.

## Design notes

- Locators and page actions live only in the `pages` classes. Test classes contain only steps and assertions.
- Explicit waits (`WebDriverWait`) are used instead of fixed sleeps.
- Each test starts a new browser, so tests are independent of each other.
