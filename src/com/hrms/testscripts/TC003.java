package com.hrms.testscripts;

import org.apache.log4j.xml.DOMConfigurator;
import org.testng.annotations.Test;

import com.hrms.lib.AddNewEmployeePage;
import com.hrms.lib.LoginPage;
import com.hrms.lib.LogoutPage;
import com.hrms.utility.BaseClass;

public class TC003 {
	
	@Test
	public void tc003() {
		
		DOMConfigurator.configure("Log4j.xml");
		
		BaseClass.applicationopen();
		LoginPage.TC001("sureshit", "sureshit");
		AddNewEmployeePage.TC003("Anand", "Kalyan");
		LogoutPage.TC002();
		BaseClass.closeApplication();
	}

}
