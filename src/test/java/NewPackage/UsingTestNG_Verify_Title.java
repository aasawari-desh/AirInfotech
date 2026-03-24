package NewPackage;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UsingTestNG_Verify_Title {

    WebDriver driver;
    WebDriverWait wait;
    String baseUrl = "https://airinfotech.in/login";

    @BeforeTest
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(baseUrl);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ✅ LOGIN + TITLE VERIFICATION
    @Test(priority = 1)
    public void loginWithValidCredentials() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")))
                .sendKeys("aasawarideshmukh34@gmail.com");

        driver.findElement(By.id("id_password"))
                .sendKeys("aasawarid");

        driver.findElement(By.id("btnSearch")).click();

        // Verify login by title
        wait.until(ExpectedConditions.titleContains("AIR"));
        Assert.assertEquals(driver.getTitle(), "AIR InfoTech");

        System.out.println("Login successful");
    }

    // ✅ DEFAULT SEARCH – "culpable homicide"
    @Test(priority = 2, dependsOnMethods = "loginWithValidCredentials")
    public void defaultSearchTest() throws InterruptedException {

        // Default search input
        WebElement searchField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("txtSearch")));

        searchField.clear();
        searchField.sendKeys("culpable homicide");

        // Search button
        WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("btnSearch")));

        searchButton.click();
        
        Thread.sleep(1000);
        
        // Open first search result
        WebElement firstResult = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/div[1]/div[1]/div/div/div[2]/div/div[2]/div[2]/div/div/div[1]")));

        firstResult.click();

        System.out.println("Searched keyword: culpable homicide");
        System.out.println("Open first search result");
    }

    // ✅ LOGOUT + CLOSE BROWSER
    @AfterTest
    public void tearDown() throws InterruptedException {

        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[normalize-space()='Logout']"))).click();
            System.out.println("Logout successful");
        } catch (Exception e) {
            System.out.println("Logout button not found");
        }

        Thread.sleep(1000);
        driver.quit();
    }
}
