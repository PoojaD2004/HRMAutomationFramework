package com.hrm.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.hrm.base.Keyword;

public class DashboardPage {

	@FindBy(xpath="//h6[text()='Dashboard']")
	WebElement dashboard;
	
	@FindBy(xpath = "//p[text()='Time at Work']")
    private WebElement timeAtWorkWidget;

    @FindBy(xpath = "//p[text()='My Actions']")
    private WebElement myActionsWidget;

    @FindBy(xpath = "//p[text()='Quick Launch']")
    private WebElement quickLaunchWidget;

    @FindBy(xpath = "//p[text()='Buzz Latest Posts']")
    private WebElement buzzLatestPostsWidget;

    @FindBy(xpath = "//p[text()='Employees on Leave Today']")
    private WebElement employeesOnLeaveWidget;

    
	
	 public DashboardPage() {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(Keyword.driver, this);
	}
	
	public String getDashBoardText() {
	  return dashboard.getText();
	}
	
	public boolean areDashboardWidgetsDisplayed() {
        return timeAtWorkWidget.isDisplayed()
                && myActionsWidget.isDisplayed()
                && quickLaunchWidget.isDisplayed()
                && buzzLatestPostsWidget.isDisplayed()
                && employeesOnLeaveWidget.isDisplayed();
    }
}
