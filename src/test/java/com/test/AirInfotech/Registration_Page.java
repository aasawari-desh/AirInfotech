package com.test.AirInfotech;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Registration_Page {
	public WebDriver driver;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // =========================
    // ✅ Positive Data Provider
    // =========================
    @DataProvider(name = "positiveData")
    public Object[][] positiveData() {
        String uniqueEmail = "john.doe." + System.currentTimeMillis() + "@gmail.com";
        return new Object[][]{
            {"John", "Doe", uniqueEmail, "9876543210", "Password@123", "Password@123", "123 Street", "Mumbai", "Maharashtra", "400001", true, "positive"}
        };
    }

    // =========================
    // ❌ Negative Data Provider
    // =========================
    @DataProvider(name = "negativeData")
    public Object[][] negativeData() {
        return new Object[][]{
            {"", "Doe", "user1@gmail.com", "9876543210", "Password@123", "Password@123", "Street", "Mumbai", "MH", "400001", true, "missingFirstName"},
            {"Jane", "Smith", "jane.smith@gmail.com", "9123456789", "Password@123", "Mismatch123", "456 Avenue", "Delhi", "Delhi", "110001", true, "passwordMismatch"},
            {"Jane", "Smith", "invalid-email", "9123456789", "Password@123", "Password@123", "456 Avenue", "Delhi", "Delhi", "110001", true, "invalidEmail"},
            {"Alice", "Wonder", "alice@example.com", "9876543210", "Password@123", "Password@123", "Wonderland", "Kolkata", "WB", "700001", false, "tncNotAccepted"},
            {"Jack", "Brown", "jack.brown@example.com", "9123456789", "123", "123", "789 Road", "Chennai", "TN", "600001", true, "weakPassword"},
        };
    }

    // ======================
    // ✅ Positive Test Case
    // ======================
    @Test(dataProvider = "positiveData")
    public void positiveRegistrationTest(String fname, String lname, String email, String mobile,
                                         String password, String confirmPassword, String address,
                                         String city, String state, String pincode,
                                         boolean acceptTnc, String testCase) {
        boolean alertShown = submitForm(fname, lname, email, mobile, password, confirmPassword,
                                        address, city, state, pincode, acceptTnc);

        Assert.assertTrue(alertShown, "[FAIL] Expected alert not shown for positive test: " + testCase);
        System.out.println("[PASS] Positive test passed: " + testCase);
    }

    // ======================
    // ❌ Negative Test Case
    // ======================
    @Test(dataProvider = "negativeData")
    public void negativeRegistrationTest(String fname, String lname, String email, String mobile,
                                         String password, String confirmPassword, String address,
                                         String city, String state, String pincode,
                                         boolean acceptTnc, String testCase) {
        boolean alertShown = submitForm(fname, lname, email, mobile, password, confirmPassword,
                                        address, city, state, pincode, acceptTnc);

        Assert.assertFalse(alertShown, "[FAIL] Unexpected alert shown for negative test: " + testCase);
        System.out.println("[PASS] Negative test passed (no alert): " + testCase);
    }

    // ======================
    // 🔁 Reusable Form Logic
    // ======================
    public boolean submitForm(String fname, String lname, String email, String mobile,
                              String password, String confirmPassword, String address,
                              String city, String state, String pincode, boolean acceptTnc) {
        try {
            driver.get("https://airinfotech.in/register");
            Thread.sleep(2000); // Let page load

            driver.findElement(By.name("fname")).sendKeys(fname);
            driver.findElement(By.name("lname")).sendKeys(lname);
            driver.findElement(By.name("email")).sendKeys(email);
            driver.findElement(By.name("mobile")).sendKeys(mobile);
            driver.findElement(By.name("password")).sendKeys(password);
            driver.findElement(By.name("repassword")).sendKeys(confirmPassword);
            driver.findElement(By.name("address")).sendKeys(address);
            driver.findElement(By.name("city")).sendKeys(city);
            driver.findElement(By.name("state")).sendKeys(state);
            driver.findElement(By.name("pincode")).sendKeys(pincode);

            Select countrySelect = new Select(driver.findElement(By.id("country")));
            countrySelect.selectByValue("IND");

            if (acceptTnc) {
                try {
                    WebElement checkbox = driver.findElement(By.name("tncaccept"));
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkbox);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
                } catch (Exception e) {
                    System.out.println("Checkbox click failed: " + e.getMessage());
                }
            }

            driver.findElement(By.id("btnSubmit")).click();

            // Wait for alert (up to 5 seconds)
            for (int i = 0; i < 5; i++) {
                try {
                    Alert alert = driver.switchTo().alert();
                    System.out.println("Alert Text: " + alert.getText());
                    alert.accept();
                    return true;
                } catch (NoAlertPresentException e) {
                    Thread.sleep(1000);
                }
            }

        } catch (Exception e) {
            System.out.println("Exception in form submission: " + e.getMessage());
        }

        return false;
    }
}