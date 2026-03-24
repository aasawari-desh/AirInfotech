package com.test.boss;

	import org.openqa.selenium.By; 
	import org.openqa.selenium.WebDriver; 
	import org.openqa.selenium.WebElement; 
	import org.openqa.selenium.firefox.FirefoxDriver; 
	import org.openqa.selenium.interactions.Actions; 

	public class DragAndDropAction { 
	public static void main(String[] args) 
	{ 
	   WebDriver driver = new FirefoxDriver(); 
	   driver.manage().window().maximize(); 
	  
	   String URL = "https://selenium08.blogspot.com/2020/01/drag-drop.html"; 
	   driver.get(URL); 

	// Locate WebElements by By.id. 
	   WebElement src = driver.findElement(By.id("draggable")); 
	   WebElement trgt = driver.findElement(By.id("droppable")); 

	// Create an object of Actions class and pass the driver object reference to its constructor. 
	   Actions actions = new Actions(driver); 

	// Call dragAndDrop() method of actions class. 
	   actions.dragAndDrop(src, trgt);  //Drag the WebElement “Scientech Easy” rectangle to the “Drop here” rectangle.
	   actions.build().perform(); 
	  
	// Display a message on the console.
	   System.out.println("Drag and drop action has been performed successfully"); 
	  } 
	}
