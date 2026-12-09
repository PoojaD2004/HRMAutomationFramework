package com.hrm.testcases;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.hrm.base.SetUp;
import com.hrm.pages.DashboardPage;
import com.hrm.pages.LoginPage;
import com.hrm.pages.ResetPasswordPage;

import io.qameta.allure.testng.AllureTestNg;
//@Listeners(AllureTestNg.class)
public class LoginTestCases extends SetUp {

	
	@Test
	public void verifyThatUserCanLoginWithValidCredentials() {
		LoginPage login = new LoginPage();

		login.enterUserName("Admin");
		login.enterPassword("admin123");
		login.clickLoginBtn();

		DashboardPage dashboard = new DashboardPage();
		String dashboardText = dashboard.getDashBoardText();
		Assert.assertEquals(dashboardText, "Dashboard");
	}

	@Test
	public void verifyThatUserCannotLoginWithInvalidCredentials() {
		LoginPage login = new LoginPage();

		login.enterUserName("Admin");
		login.enterPassword("Invalid");
		login.clickLoginBtn();

		String loginErrMsg = login.getErrorMsg();
		Assert.assertEquals(loginErrMsg, "Invalid credentials");
	}
//
//	@Test
//	public void verifyLoginWithBlankCredentials() {
//		LoginPage login = new LoginPage();
//
//		// Leave username and password blank
//		login.clickLoginBtn();
//
//		String usernameErrMsg = login.getUsernameErrorMsg();
//		String passwordErrMsg = login.getPasswordErrorMsg();
//
//		Assert.assertEquals(usernameErrMsg, "Required");
//		Assert.assertEquals(passwordErrMsg, "Required");
//	}
//
//	@Test
//	public void verifyLoginWithBothInvalidCredentials() {
//
//		LoginPage login = new LoginPage();
//		login.enterUserName("InvalidUser");
//		login.enterPassword("Invalid123");
//		login.clickLoginBtn();
//
//		String actualMsg = login.getErrorMsg();
//
//		Assert.assertEquals(actualMsg, "Invalid credentials");
//	}
//
//	@Test
//	public void verifyPasswordIsMasked() {
//
//		LoginPage login = new LoginPage();
//		login.enterPassword("admin123");
//
//		String actualType = login.getPasswordFieldType();
//		Assert.assertEquals(actualType, "password");
//	}
//
//	@Test
//	public void verifyForgotPasswordNavigation() {
//		LoginPage login = new LoginPage();
//		login.clickForgotPassword();
//		Assert.assertTrue(new ResetPasswordPage().isUserNameTxtBxPresent());

	//}

}
