package com.test.AirInfotech;

import java.time.Duration;
import java.util.Scanner;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Contact_Us {
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		try {
			driver.navigate().to("https://airinfotech.in/contact");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			JavascriptExecutor js = (JavascriptExecutor) driver;

			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement contactModule = wait1
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Contact')]")));
			contactModule.click();
			System.out.println("Opened contact us module");
			Thread.sleep(3000);

			Scanner scanner = new Scanner(System.in);
			boolean continueInput = true;

			while (continueInput) {
				// Put name
				WebElement nameField1 = wait1
						.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='name']"))); // Corrected
																												// XPath
																												// for
																												// name
																												// field
				js.executeScript("arguments[0].scrollIntoView(true);", nameField1);
				js.executeScript("arguments[0].value = '';", nameField1); // Clear input with JavaScript
				nameField1.click();
				System.out.print("Enter name: ");
				String name = scanner.nextLine(); // Corrected variable assignment
				nameField1.sendKeys(name);

				Thread.sleep(2000);

				// Email input
				System.out.print("Enter email: ");
				String email = scanner.nextLine(); // Corrected variable assignment
				WebElement emailField = wait1
						.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='email']")));
				emailField.click();
				emailField.sendKeys(email);

				Thread.sleep(2000);

				// Mobile input
				System.out.print("Enter mobile no.: ");
				String mobile = scanner.nextLine(); // Corrected variable assignment
				WebElement mobileField = wait1
						.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='mobileNumber']")));
				js.executeScript("arguments[0].value = '';", mobileField);
				mobileField.click();
				mobileField.sendKeys(mobile);

				Thread.sleep(1000);

				// Message input
				WebElement messageField = wait1
						.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@name='message']")));
				js.executeScript("arguments[0].value = '';", messageField); // Clear input with JavaScript
				messageField.click();
				System.out.println("Enter your message:");
				String message = scanner.nextLine();
				messageField.sendKeys(message);

				Thread.sleep(1000);

				// Click the submit button
				WebElement submitButton = wait1.until(
						ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Submit')]")));
				submitButton.click();
				System.out.println("Form submitted.");

				Thread.sleep(2000);
				// Wait for the thank you message after form submission
				WebElement thankYouMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//div[contains(text(),'Thank you. We will get in touch with you.')]")));
				String confirmationText = thankYouMessage.getText();
				System.out.println("Confirmation Message: " + confirmationText);

				// Ask for more input
				System.out.print("Do you want to input data for another user? (yes/no): ");
				String response = scanner.nextLine();
				if (!response.equalsIgnoreCase("yes")) {
					continueInput = false;
					System.out.println("Exiting input loop.");
				}
			}

			scanner.close();
			driver.quit();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
