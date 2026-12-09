package com.hrm.utils;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.hrm.base.Keyword;

public class WaitFor {

	private static WebDriverWait wait;
	
	static {
		wait=new WebDriverWait(Keyword.driver,Duration.ofSeconds(5));
		wait.withMessage("Element did not exist..");
		wait.pollingEvery(Duration.ofMillis(500));
		wait.ignoring(NoSuchElementException.class);
	}
	
	public static void elementToBePresent(By e) {
		wait.until(ExpectedConditions.presenceOfElementLocated(e));
	}
	
	
}
