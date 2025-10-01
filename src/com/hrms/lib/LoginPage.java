package com.hrms.lib;

import org.openqa.selenium.By;
import org.testng.Reporter;

import com.hrms.utility.BaseClass;
import com.hrms.utility.Log;

public class LoginPage extends BaseClass{
	
	
	static By textbox_loginname =By.name("txtUserName");
	static By textbox_password = By.name("txtPassword");
	static By button_login = By.name("Submit");
	
	public static void TC001 (String username, String password) {
		
		driver.findElement(textbox_loginname).sendKeys(username);
		driver.findElement(textbox_password).sendKeys(password);
		driver.findElement(button_login).click();
		
		System.out.println("Login completed");
		
		Reporter.log("Login completed");
		
		Log.info("Login Completed");
	}

}
