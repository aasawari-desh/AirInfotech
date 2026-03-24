package NewPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

public class LoginTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"aasawarideshmukh34@gmail.com", "aasawari1", true},
            {"uddeshwadi786@gmail.com", "uddesh@123", true},
            {"aasawarideshmukh34", "aa   sawari1", false},
            {"", "123", false},
            {"abc", "", false},
            {"", "", false}
        };
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, boolean isSuccessExpected) {

        driver.get("https://airinfotech.in/login");

        // Wait for input fields to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
        WebElement usernameField = driver.findElement(By.name("email"));
        WebElement passwordField = driver.findElement(By.id("id_password"));
        WebElement loginButton = driver.findElement(By.id("btnSearch"));

        // Clear fields before inputting
        usernameField.clear();
        passwordField.clear();
        usernameField.sendKeys(username);
        passwordField.sendKeys(password);
        loginButton.click();

        if (isSuccessExpected) {
            // Wait for element that indicates successful login
            List<WebElement> isLoggedIn = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//button[contains(text(), 'Logout')]"), 0));

            Assert.assertEquals(isLoggedIn, "Login should succeed for: " + username);
        } else {
            // Wait for error message
            boolean isErrorVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("errorMessage"))).isDisplayed();

            Assert.assertTrue(isErrorVisible, "Error message should be shown for: " + username);
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
