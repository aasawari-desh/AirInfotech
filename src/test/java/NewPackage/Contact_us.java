package NewPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Contact_us {

    @Test
    public void testValidContactUsFormSubmission() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://airinfotech.in/contact");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Wait for name field
        WebElement nameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        nameField.sendKeys("Sonu Deshmukh");

        driver.findElement(By.name("email"))
                .sendKeys("aasawarideshmukh34@gmail.com");

        driver.findElement(By.name("mobileNumber"))
                .sendKeys("9021202797");

        driver.findElement(By.name("message"))
                .sendKeys("Test Message");

        // Click Submit
        WebElement submitBtn = driver.findElement(
                By.xpath("//button[contains(text(),'Submit')]"));
        submitBtn.click();

        // Wait for success message
        WebElement successMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(text(),'Thank')]")));

        Assert.assertTrue(successMsg.isDisplayed());

        driver.quit();
    }
}
