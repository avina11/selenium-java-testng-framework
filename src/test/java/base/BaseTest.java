package base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;

/**
 * Parent class for every test class.
 * It starts a fresh Chrome browser before each test and closes it afterwards,
 * so tests never depend on each other.
 */
public class BaseTest {

    /** Public practice website used by all tests. */
    protected static final String BASE_URL = "https://www.saucedemo.com";

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        // Selenium Manager (built into Selenium 4) downloads the matching chromedriver automatically.
        driver = new ChromeDriver(buildChromeOptions());
        if (!isHeadless()) {
            driver.manage().window().maximize();
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            // Save a screenshot only when a test fails, to help with debugging.
            if (result.getStatus() == ITestResult.FAILURE) {
                takeScreenshot(result.getName());
            }
            driver.quit();
        }
    }

    /** Headless mode is OFF by default. Turn it on with: mvn test -Dheadless=true */
    private boolean isHeadless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    private ChromeOptions buildChromeOptions() {
        ChromeOptions options = new ChromeOptions();

        if (isHeadless()) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            // These two flags help Chrome run inside CI servers and containers.
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        // Turn off Chrome's "save password" and "password leak" pop-ups,
        // because they can cover the page and block clicks during the checkout test.
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-notifications");

        return options;
    }

    private void takeScreenshot(String testName) {
        try {
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path folder = Paths.get("target", "screenshots");
            Files.createDirectories(folder);
            Files.copy(source.toPath(), folder.resolve(testName + ".png"),
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException | RuntimeException e) {
            System.out.println("Could not save screenshot: " + e.getMessage());
        }
    }
}
