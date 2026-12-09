package com.hrm.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.hrm.base.Keyword;

public class LoginPage {

	@FindBy(name = "username")
	WebElement userNameTxt;

	@FindBy(css = "input[placeholder='Password']")
	WebElement passwordTxt;

	@FindBy(css = "button[type='submit']")
	WebElement loginBtn;

	@FindBy(xpath = "//p[text()='Invalid credentials']")
	WebElement errorMsg;

	 
    @FindBy(xpath="//input[@name='username']/following::span[1]")
    WebElement usernameError;


	@FindBy(xpath="//input[@name='password']/following::span[1]")
    WebElement passwordError;
	
	@FindBy(css="p.orangehrm-login-forgot-header")
	WebElement forgotPassword;
	
	public LoginPage() {
		PageFactory.initElements(Keyword.driver, this);
	}

	public void enterUserName(String userName) {
		userNameTxt.sendKeys(userName);
	}

	public void enterPassword(String password) {
		passwordTxt.sendKeys(password);
	}

	public void clickLoginBtn() {
		loginBtn.click();
	}

	public String getErrorMsg() {
		return errorMsg.getText();
	}

	public String getUsernameErrorMsg() {
		// TODO Auto-generated method stub
		return usernameError.getText();
	}
	
	public String getPasswordErrorMsg() {
	    return passwordError.getText();
	}

	public String getPasswordFieldType() {
		// TODO Auto-generated method stub
		return passwordTxt.getAttribute("type");
	}

	public void clickForgotPassword() {
		// TODO Auto-generated method stub
		forgotPassword.click();
	}

}
