package com.test.AirInfotech;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class test {

    public WebDriver login() {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://air-infotech-pro.airinfotech.in/login");

        // -------- Username --------
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@type='text']")
        ));
        username.sendKeys("simadesh@gmail.com");

        // -------- Password --------
        WebElement password = driver.findElement(
                By.xpath("//input[@type='password']")
        );
        password.sendKeys("123456789");

        // -------- Login Button --------
        WebElement loginBtn = driver.findElement(
                By.xpath("//button[contains(text(),'Login')]")
        );
        loginBtn.click();


        System.out.println("Login successful");

        return driver;
    }
}
