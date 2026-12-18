package com.hrm.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.hrm.base.SetUp;
import com.hrm.pages.DashboardPage;
import com.hrm.pages.LoginPage;

public class DashBoardTestCases extends SetUp{

	@Test
	public void verifyDashboardWidgetsAreDisplayed() {

	    LoginPage login = new LoginPage();
	    login.enterUserName("Admin");
	    login.enterPassword("admin123");
	    login.clickLoginBtn();

	    DashboardPage dashboard = new DashboardPage();

	    Assert.assertTrue(
	        dashboard.areDashboardWidgetsDisplayed(),
	        "One or more dashboard widgets are not displayed"
	    );
	  }
	
}
