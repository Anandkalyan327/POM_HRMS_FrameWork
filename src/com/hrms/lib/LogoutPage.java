package com.hrms.lib;

import org.openqa.selenium.By;
import org.testng.Reporter;

import com.hrms.utility.BaseClass;
import com.hrms.utility.Log;

public class LogoutPage extends BaseClass{
	
	static By link_logout = By.linkText("Logout");
	
	public static void TC002() {
		
		driver.findElement(link_logout).click();
		
		System.out.println("Logout completed");
		Reporter.log("Logout Completed");
		Log.info("Logout completed");
	}

}
