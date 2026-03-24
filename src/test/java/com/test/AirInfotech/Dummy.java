package com.test.AirInfotech;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;

public class Dummy {
    WebDriver driver;

    @BeforeClass
    public void setup() throws Exception {
        // Assuming you have a Login class with a login method that returns a WebDriver
    	For_Single_UserLogin login = new For_Single_UserLogin();
    	driver = login.login();  // Call the login method to get the WebDriver
        System.out.println("Title: " + driver.getTitle());  // Output the page title
    }

    @Test
    public void testCitationSearch() {
        // Navigate to the website
        driver.get("https://airinfotech.in");

        // Locate the search box and enter the citation
        WebElement searchBox = driver.findElement(By.id("searchBox"));
        searchBox.sendKeys("Aironline 2018 SC 345");

        // Click the search button
        WebElement searchButton = driver.findElement(By.id("searchButton"));
        searchButton.click();

        // Wait for search results to load with WebDriverWait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Updated constructor
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='citation-result']")));

        // Verify if citation appears in the results
        List<WebElement> results = driver.findElements(By.xpath("//div[@class='citation-result']"));
        boolean citationFound = false;
        for (WebElement result : results) {
            if (result.getText().contains("Aironline 2018 SC 345")) {
                citationFound = true;
                break;
            }
        }

        // Assertion to validate test result
        Assert.assertTrue(citationFound, "Citation 'Aironline 2018 SC 345' not found in search results!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();  // Close the browser and clean up the WebDriver
        }
    }
}
