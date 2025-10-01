package com.hrms.lib;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

import com.hrms.utility.BaseClass;
import com.hrms.utility.Log;

public class AddNewEmployeePage extends BaseClass{

	static By link_pim = By.linkText("PIM");
	static By link_addemployee = By.xpath("//span[text()='Add Employee']");
	static  String frame_id = "rightMenu";
	static By textbox_lastname = By.name("txtEmpLastName");
	static By textbox_firstname = By.name("txtEmpFirstName");
	static By photo = By.name("photofile");
	static String photopath = "C:\\\\\\\\Users\\\\\\\\anand\\\\\\\\OneDrive\\\\\\\\Pictures\\\\\\\\Camera imports\\\\\\\\2022-08-06\\\\\\\\4330.jpg";
	static By button_save = By.xpath("//input[@value='Save']"); 
	
	public static void TC003 (String lastname, String firstname) {
		
		
		Actions ac= new Actions(driver);
		
		ac.moveToElement(driver.findElement(link_pim)).perform();
		
		driver.findElement(link_addemployee).click();
		
		driver.switchTo().frame(frame_id);
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		
		WebElement element1 =wait.until(ExpectedConditions.visibilityOfElementLocated((textbox_lastname)));
		
		element1.sendKeys(lastname);
		
		
		driver.findElement(textbox_firstname).sendKeys(firstname);
		
		WebElement element=driver.findElement(photo);
		
		element.sendKeys(photopath);
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("wait_mask")));
		
		driver.findElement(button_save).click();
		
		driver.switchTo().defaultContent();
		
		System.out.println("New Employee added");
		
		Reporter.log("New Employee added");
		
		Log.info("New Employee added");
	}
	
}
