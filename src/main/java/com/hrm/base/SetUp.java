package com.hrm.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.hrm.utils.ConfigRead;

public class SetUp {

	@BeforeMethod
	public static void setUp() {
		Keyword.openBrowser(ConfigRead.getBrowserName());
		Keyword.openUrl(ConfigRead.getUrl());
	}
	
	@AfterMethod
	public static void tearDown() {
		
		Keyword.closeBrowser();
		
	}
	
}

