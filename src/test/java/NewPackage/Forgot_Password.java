package NewPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.Scanner;

public class Forgot_Password {

	 WebDriver driver;

	    @BeforeClass
	    public void setup() {
	        WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	       
	    }
        // Initialize Scanner for user input
        Scanner scanner = new Scanner(System.in);
        boolean continueInput = true;
        
        @Test
        public void forgotPasswordFlow() throws Exception {
        // Navigate to the login page
        driver.get("https://airinfotech.in/login");
        Thread.sleep(2000);

        while (continueInput) {
            // Click on "Forgot Password?"
            driver.findElement(By.xpath("//a[contains(text(),'Forgot Password?')]")).click();
            Thread.sleep(2000);

            // Prompt user to enter email
            System.out.print("Enter your email: ");
            String email = scanner.nextLine();

            // Enter the email in the input field
            driver.findElement(By.xpath("//input[@type='text']")).sendKeys(email);
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            Thread.sleep(2000);

            // Handle the alert for "OK" confirmation
            driver.switchTo().alert().accept();
            System.out.println("Alert is handled");

            Thread.sleep(2000);

            // Prompt user to enter OTP
            System.out.print("Enter the OTP: ");
            String otp = scanner.nextLine();

            // Enter the OTP in the input field
            driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div[1]/div[1]/div/input")).sendKeys(otp);
            System.out.println("OTP entered");

            Thread.sleep(2000);
            // Click on submit button
            driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div[1]/div[2]/button[1]")).click();
            System.out.println("Verify OTP");

            Thread.sleep(2000);
            // Handle the alert for final confirmation
            driver.switchTo().alert().accept();
            System.out.println("Final alert is handled");

            Thread.sleep(2000);
            System.out.print("Enter newPassword: ");
            String newPassword = scanner.nextLine();
            driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div/div/div/div/div/form/div[1]/div/input")).sendKeys(newPassword);

            Thread.sleep(2000);
            System.out.print("Enter retypePassword: ");
            String retypePassword = scanner.nextLine();
            driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div/div/div/div/div/form/div[2]/div/input")).sendKeys(retypePassword);

            Thread.sleep(2000);
            driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div/div/div/div/div/form/div[3]/button")).click();
            System.out.print("New password submitted");

            Thread.sleep(2000);
            // Handle the alert for final confirmation
            driver.switchTo().alert().accept();
            System.out.println("Password reset pop-up");

            // Redirect back to the login page
            driver.navigate().to("https://airinfotech.in/login");
            System.out.println("Redirected to login page.");

            // Automatically log in with the new password
            Thread.sleep(2000);
            driver.findElement(By.xpath("//input[@name='email']")).sendKeys(email); // Adjust XPath for email field
            driver.findElement(By.xpath("//input[@name='password']")).sendKeys(newPassword); // Adjust XPath for password field
            driver.findElement(By.xpath("//body/div[1]/div[1]/div[1]/div[3]/div[1]/div[1]/login-form[1]/div[1]/form[1]/div[3]/div[1]/span[1]")).click();
            
            Thread.sleep(1000);
            driver.findElement(By.tagName("i")).click();
            System.out.println("enable eye button of new password.");
            
            Thread.sleep(2000);
            driver.findElement(By.xpath("//button[@type='submit']")).click(); // Adjust XPath for login button
            System.out.println("Logged in automatically with new password.");

            Thread.sleep(2000);

            // Logout and redirect back to forgot password login page
            driver.findElement(By.xpath("//body/div[1]/div[1]/div[1]/div[1]/ng-include[1]/div[1]/div[3]/div[1]/span[3]/button[1]")).click();
            System.out.println("Logout automatically");

            driver.navigate().to("https://airinfotech.in/login");
            System.out.println("Redirected back to forgot password page.");

       //      Ask user if they want to make another change or exit
            System.out.print("Do you want to input data for another user? (yes/no): ");
            String response = scanner.nextLine();
            if (!response.equalsIgnoreCase("yes")) {
                continueInput = false;
                System.out.println("Exiting input loop.");
            }
        }
        }
        @AfterClass
        public void tearDown() {
            driver.quit();
        }
}
