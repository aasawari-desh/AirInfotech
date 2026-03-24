package com.test.AirInfotech;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class crossBrowserTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String bn;

        while (true) {
            System.out.println("\nEnter browser name (chrome/firefox/edge) or type 'exit' to stop:");
            bn = sc.nextLine();

            if (bn.equalsIgnoreCase("exit")) {
                System.out.println("Exiting the browser test loop.");
                break;
            }

            RemoteWebDriver driver = null;

            try {
                switch (bn.toLowerCase()) {
                    case "chrome":
                        WebDriverManager.chromedriver().setup();
                        driver = new ChromeDriver();
                        break;
                    case "firefox":
                        WebDriverManager.firefoxdriver().setup();
                        driver = new FirefoxDriver();
                        break;
                    case "edge":
                        WebDriverManager.edgedriver().setup();
                        driver = new EdgeDriver();
                        break;
                    default:
                        System.out.println("Invalid browser name. Please enter chrome, firefox, or edge.");
                        continue;
                }

                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                driver.get("https://airinfotech.in");

                // Optional: wait a bit before closing (so you can see the browser opened)
                Thread.sleep(3000);

                driver.quit();
            } catch (Exception e) {
                System.out.println("Error occurred while launching browser: " + e.getMessage());
                if (driver != null) {
                    driver.quit();
                }
            }
        }

        sc.close();
    }
}
