package com.hrm.base;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Optional;

import com.hrm.exception.NoSuchBrowserException;

public class Keyword {
	
	public static RemoteWebDriver driver;

	public static void openBrowser(@Optional("chrome")String brName) {
		// TODO Auto-generated method stub
		
		if(brName.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}else if(brName.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		} else if(brName.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}else {
		
			throw new NoSuchBrowserException("Broswer is Invalid...Pls check Browser Name");
			
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
			
	}

	public static void openUrl(String url) {
		// TODO Auto-generated method stub
		driver.get(url);
		System.out.println("URL is lauanched : "+url);
	}

	public static void closeBrowser() {
		// TODO Auto-generated method stub
		Keyword.driver.quit();
		System.out.println("Browser is closed.. ");
	} 
	
	
	

}
