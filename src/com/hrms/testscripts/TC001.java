package com.hrms.testscripts;

import org.apache.log4j.xml.DOMConfigurator;
import org.testng.annotations.Test;

import com.hrms.lib.LoginPage;
import com.hrms.utility.BaseClass;

public class TC001 {
	
	@Test
	public void tc001 () {
		
		DOMConfigurator.configure("Log4j.xml");
		
		BaseClass.applicationopen();
		LoginPage.TC001("sureshit", "sureshit");
		BaseClass.closeApplication();
		
	}

}
