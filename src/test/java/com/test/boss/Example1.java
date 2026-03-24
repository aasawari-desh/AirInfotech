package com.test.boss;

import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Example1 {
    public static void main(String[] args) {
        // Set path to geckodriver if needed:
        // System.setProperty("webdriver.gecko.driver", "path/to/geckodriver");

        // Create an object of FirefoxDriver class.
        WebDriver driver = new FirefoxDriver();

        // Declare a variable URL with data type String and store the URL of the web page.
        String URL = "http://www.google.com";

        // Call navigate().to() command to navigate the URL of the web page.
        driver.navigate().to(URL);

        // Maximize browser window.
        driver.manage().window().maximize();

        // Delay for specified amount of time to load page.
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        // Declare and initialize variable to store the expected title of the webpage.
        String expectedTitle = "Google";

        // Fetch title of the web page and save it using a variable actualTitle.
        String actualTitle = driver.getTitle();

        // Compare expected title of the page with actual title and print result.
        if (expectedTitle.equals(actualTitle)) {
            System.out.println("Verification Successful – Correct title is displayed on the home webpage.");
        } else {
            System.out.println("Verification Failed: Incorrect title is displayed on the home webpage.");
        }

        // Check that “Google Search box” is enabled or not.
        WebElement searchBox = driver.findElement(By.xpath("//input[@name='q']"));
        if (searchBox.isEnabled()) {
            System.out.println("Search box is enabled. Return: " + searchBox.isEnabled());
        } else {
            System.out.println("Search box is disabled. Return: " + searchBox.isEnabled());
        }

        // Enter text in the “Google Search” box.
        searchBox.sendKeys("Selenium Tool");

        // Check that “Google Search button” is enabled or not.
        WebElement searchButton = driver.findElement(By.xpath("//input[@name='btnK']"));
        if (searchButton.isEnabled()) {
            System.out.println("Search button is enabled. Return: " + searchButton.isEnabled());
        } else {
            System.out.println("Search button is not enabled. Return: " + searchButton.isEnabled());
        }

        // Close the browser.
        driver.close();
    }
}

