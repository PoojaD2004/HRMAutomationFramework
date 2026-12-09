package com.hrm.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.hrm.base.Keyword;

public class ResetPasswordPage {

	@FindBy(css="input[name='username']")
	WebElement userNameTxtBx;
	
	public ResetPasswordPage() {
		PageFactory.initElements(Keyword.driver, this);
	}
	
	public boolean isUserNameTxtBxPresent() {
		return userNameTxtBx.isDisplayed();
	}
	
	
}
