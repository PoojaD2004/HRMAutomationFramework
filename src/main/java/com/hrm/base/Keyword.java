package com.hrm.base;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.AbstractDriverOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariOptions;
import org.testng.annotations.Optional;

import com.hrm.exception.NoSuchBrowserException;
import com.hrm.utils.ConfigRead;

public class Keyword {

	public static RemoteWebDriver driver;
	private static ThreadLocal<RemoteWebDriver> driverLocal = new ThreadLocal<RemoteWebDriver>();

	public static void setDriver(RemoteWebDriver driver) {
		driverLocal.set(driver);
	}

	public static RemoteWebDriver getDriver() {
		return driverLocal.get();
	}

	public static void unload() {
		driverLocal.get().quit();
		driverLocal.remove();
	}

	public static void openBrowser(@Optional("chrome") String brName) {
		// TODO Auto-generated method stub
		if (ConfigRead.isOnGrid()) {
			AbstractDriverOptions option = null;
			if (brName.equalsIgnoreCase("chrome")) {
				option = new ChromeOptions();
			} else if (brName.equalsIgnoreCase("firefox")) {
				option = new FirefoxOptions();
			} else if (brName.equalsIgnoreCase("safari")) {
				option = new SafariOptions();
			}

			try {
				driver = new RemoteWebDriver(new URL("http://192.168.1.4:4444"), option); // url of hub
				System.out.println("Launching tests on grid");
			} catch (MalformedURLException e) {
				throw new RuntimeException(e);
			}
		} else {
			if (brName.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if (brName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			} else if (brName.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			} else {

				throw new NoSuchBrowserException("Broswer is Invalid...Pls check Browser Name");

			}

		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

	}

	public static void openUrl(String url) {
		// TODO Auto-generated method stub
		driver.get(url);
		System.out.println("URL is lauanched : " + url);
	}

	public static void closeBrowser() {
		// TODO Auto-generated method stub
		if(ConfigRead.isOnGrid()) {
			driverLocal.get().quit();
			driverLocal.remove();
		}else {
		   driver.quit();
		}
		System.out.println("Browser is closed.. ");
	}

}
