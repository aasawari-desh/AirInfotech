package com.test.AirInfotech;

import org.openqa.selenium.WebDriver;

public class LoginDriver_return {
	
	public static void main(String[] args) throws InterruptedException {
		
		 // Create an object of the login class
        For_Single_UserLogin login = new For_Single_UserLogin();

        // Call the login method and get the WebDriver instance
        WebDriver driver = login.login();
	    
     // Print the title of the current page
        System.out.println("Title: " + driver.getTitle());
	}

}
