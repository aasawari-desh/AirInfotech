package com.test.AirInfotech;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LandmarkJudgementsOpen_1by1 {
    public static void main(String[] args) throws Exception {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        List<String> urls = new ArrayList<>();

        // Step 1: Login to the website
        driver.get("https://airinfotech.in/login");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("email")));
        driver.findElement(By.name("email")).sendKeys("aasawarideshmukh34@gmail.com");

        driver.findElement(By.name("password")).sendKeys("aasawari1");
        System.out.println("Entered username and password successfully");

        driver.findElement(By.xpath("//*[@id=\"btnSearch\"]")).click();
        System.out.println("Successfully logged in");

        // Step 2: Wait until the main content (Landmark Judgements list) is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"content-wrapper\"]/div[2]/div[2]")));

        // Step 3: Extract all URLs for Landmark Judgements
        try {
            WebElement divElement = driver.findElement(By.xpath("//*[@id=\"content-wrapper\"]/div[2]/div[2]"));
            List<WebElement> links = divElement.findElements(By.tagName("a"));

            for (WebElement link : links) {
                String url = link.getAttribute("href");
                if (url != null && !url.trim().isEmpty()) {  // Filter out empty or null URLs
                    urls.add(url);
                    System.out.println("Found URL: " + url);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Step 4: Visit each URL, display the judgement, and return to the list
        for (String url : urls) {
            try {
                driver.get(url);
                System.out.println("Opened URL: " + url);

                // Wait until the body of the judgement page is fully loaded
                wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

                // Wait for 5 seconds on each judgement page to simulate reading time
                Thread.sleep(5000);

                // Navigate back to the list of Landmark Judgements
                driver.navigate().back();

                // Wait until the list is reloaded
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"content-wrapper\"]/div[2]/div[2]")));
                System.out.println("Returned to Landmark Judgements list");
            } catch (Exception e) {
                System.err.println("Error navigating to URL: " + url);
                e.printStackTrace();
            }
        }

        // Step 5: Close the browser after visiting all pages
        driver.quit();
        System.out.println("Task completed successfully");
    }
}
