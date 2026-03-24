package com.test.AirInfotech;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.Scanner;

public class For_Multiple_UserLogins {

    public WebDriver login() throws InterruptedException { //method name as "login()"
        // Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize(); // Maximize the window

        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Loop to handle multiple user logins
        while (true) {
            // Navigate to the login page
            driver.navigate().to("https://airinfotech.in/login");
            driver.navigate().refresh(); // Refresh the page

            // Get username from user input
            System.out.print("Enter your email: ");
            String email = scanner.nextLine();

            // Get password from user input
            System.out.print("Enter your password: ");
            String password = scanner.nextLine();

            // Entering username
            Thread.sleep(1000);
            driver.findElement(By.name("email")).sendKeys(email);

            // Entering password
            Thread.sleep(1000);
            driver.findElement(By.name("password")).sendKeys(password);

            System.out.println("Entered username and password successfully.");
            Thread.sleep(1000);

            // Click login button
            driver.findElement(By.xpath("//*[@id=\"btnSearch\"]")).click();

            System.out.println("Successfully logged in.");
            Thread.sleep(2000); // Wait to observe the logged-in state

            // Ask if the user wants to log in another user
            System.out.print("Do you want to log in another user? (yes/no): ");
            String response = scanner.nextLine();

            if (!response.equalsIgnoreCase("yes")) {
                System.out.println("Ending the login process.");
                break;
            }
        }

        // Close the browser and scanner
        driver.close();
        scanner.close();
        System.out.println("Chrome is closed successfully.");

        return driver;
    }

    public static void main(String[] args) throws InterruptedException {
    	For_Multiple_UserLogins object = new For_Multiple_UserLogins();
    	object.login();
    }
}
