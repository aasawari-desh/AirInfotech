package com.test.AirInfotech;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Change_Password {

	public static void main(String[] args) throws Exception {
		For_Single_UserLogin login = new For_Single_UserLogin();
		WebDriver driver1 = login.login();

		// Initialize Scanner for user input
		Scanner scanner = new Scanner(System.in);
		boolean continueInput = true;

		while (continueInput) {
			
		System.out.println("Title: " + driver1.getTitle());
		WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(10));

			// Open account settings
			WebElement accountButton = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//body/div[1]/div[1]/div[1]/div[1]/ng-include[1]/div[1]/div[3]/div[1]/span[2]/a[1]")));
			accountButton.click();
			System.out.println("Opened account settings.");

			// Open change password page
			WebElement changePassword = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[2]/button[1]")));
			changePassword.click();
			System.out.println("Clicked on Change Password button.");

			// Take user input for passwords
			System.out.print("Enter the current password: ");
			String currentPasswordInput = scanner.nextLine();
			WebElement currentPassword = wait.until(ExpectedConditions.elementToBeClickable(By
					.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/form[1]/div[1]/div[1]/input[1]")));
			currentPassword.sendKeys(currentPasswordInput);

			System.out.print("Enter the new password: ");
			String newPasswordInput = scanner.nextLine();
			WebElement newPassword = wait.until(ExpectedConditions.elementToBeClickable(By
					.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/form[1]/div[2]/div[1]/input[1]")));
			newPassword.sendKeys(newPasswordInput);

			System.out.print("Retype the new password: ");
			String retypePasswordInput = scanner.nextLine();
			WebElement retypePassword = wait.until(ExpectedConditions.elementToBeClickable(By
					.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/form[1]/div[3]/div[1]/input[1]")));
			retypePassword.sendKeys(retypePasswordInput);

			WebElement updateButton = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Update')]")));
			updateButton.click();
			System.out.println("Password updated successfully.");

			// Redirect back to the login page
			driver1.navigate().to("https://airinfotech.in/login");
			System.out.println("Redirected to login page.");

			// Perform login with updated password
			System.out.print("Enter your email for login: ");
			String emailInput = scanner.nextLine();

			// Automatically log in with the new password
			Thread.sleep(2000);
			driver1.findElement(By.xpath("//input[@name='email']")).sendKeys(emailInput);
			driver1.findElement(By.xpath("//input[@id='id_password']")).sendKeys(newPasswordInput); // for login with new password
			driver1.findElement(By.xpath("//body/div[1]/div[1]/div[1]/div[3]/div[1]/div[1]/login-form[1]/div[1]/form[1]/div[3]/div[1]/span[1]")).click();
			System.out.println("Enable eye button of new password.");

			Thread.sleep(2000);
			driver1.findElement(By.xpath("//button[@type='submit']")).click(); // Adjust XPath for login button
			System.out.println("Logged in automatically with new password.");
			
			// Ask user if they want to make another change or exit
			System.out.print("Do you want to input data for another user? (yes/no): ");
			String response = scanner.nextLine();
			if (!response.equalsIgnoreCase("yes")) {
				continueInput = false;
				System.out.println("Exiting input loop.");
			}
		}

		// Close the scanner to avoid resource leak
		scanner.close();
		driver1.quit();
	}
}
