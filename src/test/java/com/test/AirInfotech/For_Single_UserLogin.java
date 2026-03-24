package com.test.AirInfotech;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class For_Single_UserLogin {

    // Method to perform login and return WebDriver instance
    public WebDriver login() throws InterruptedException {
        // Setup WebDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Navigate to login URL
        driver.navigate().to("https://airinfotech.in/login");

        // Maximize window
        driver.manage().window().maximize();

        // Refresh the page
        driver.navigate().refresh();

        // Enter username
        Thread.sleep(1000);
        driver.findElement(By.name("email")).sendKeys("aasawarideshmukh34@gmail.com");

        // Enter password
        Thread.sleep(1000);
        driver.findElement(By.name("password")).sendKeys("aasawarid");

        System.out.println("Entered username and password successfully");

        // Click on login button
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"btnSearch\"]")).click();

        System.out.println("User successfully logged in");

        // Wait for the page to load
        Thread.sleep(2000);

        // Return the WebDriver instance
        return driver;
    }

    // Main method for standalone testing (optional)
    public static void main(String[] args) throws InterruptedException {
        For_Single_UserLogin Object = new For_Single_UserLogin();
        Object.login();
    }

//	public String getEmail() {
//		// TODO Auto-generated method stub
//		return null;
//	}

	}

