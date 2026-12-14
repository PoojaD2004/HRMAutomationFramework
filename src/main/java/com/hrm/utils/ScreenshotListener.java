package com.hrm.utils;


import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.assertthat.selenium_shutterbug.core.Capture;
import com.assertthat.selenium_shutterbug.core.Shutterbug;
import com.hrm.base.Keyword;

import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;

public class ScreenshotListener implements ITestListener{

	@Override
	public void onTestFailure(ITestResult result) {
		 String testName = result.getMethod().getMethodName();
		System.out.println("ScreenshotListener executed for: "
	            + result.getName());
		 try {
		        // Capture screenshot
		        byte[] screenshot = Shutterbug
		                .shootPage(Keyword.driver, Capture.FULL)
		                .getBytes();

		        // Save screenshot in project folder
		        Path screenshotDir = Paths.get("screenshots");
		        Files.createDirectories(screenshotDir);

		        Path screenshotPath = screenshotDir.resolve(testName + ".png");

		        Files.write(screenshotPath, screenshot);

		        // Attach screenshot to Allure
		        Allure.attachment(
		                "Screenshot - " + testName,
		                "image/png",
		                new ByteArrayInputStream(screenshot),
		                AttachmentOptions.withFileExtension(".png")
		        );

		        System.out.println("Screenshot saved: " + screenshotPath.toAbsolutePath());

		    } catch (IOException e) {
		        e.printStackTrace();
		    }
	}
}
