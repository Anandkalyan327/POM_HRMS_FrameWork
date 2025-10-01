package com.hrms.utility;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;

public class BaseClass {
	
	public static WebDriver driver;
	
	public static void applicationopen() {
		
		driver =new FirefoxDriver();
		
		driver.navigate().to("https://ctcorphyd.com/SureshIT/login.php");
		
		System.out.println("Application Opened");
		
		Reporter.log("Application Opened");
		
		Log.info("Application opened");
		
	}

	public static void closeApplication() {
		driver.quit();
		
        System.out.println("Application Closed");
		
		Reporter.log("Application Closed");
		
		Log.info("Application Closed");

		
	}
}
