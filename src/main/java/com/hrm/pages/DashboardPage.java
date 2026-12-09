package com.hrm.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.hrm.base.Keyword;

public class DashboardPage {

	@FindBy(xpath="//h6[text()='Dashboard']")
	WebElement dashboard;
	
	 public DashboardPage() {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(Keyword.driver, this);
	}
	
	public String getDashBoardText() {
	  return dashboard.getText();
	}
}
