package com.hrm.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigRead {

	public static String getValue(String filePath, String key) {
		try {
			FileInputStream fis = new FileInputStream(filePath);
			Properties prop = new Properties();
			prop.load(fis);
			return prop.getProperty(key);
		} catch (FileNotFoundException e) {
			throw new RuntimeException(e);
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	private static String filePath = "/src/main/resources/Config.properties";
	private static String baseDir = System.getProperty("user.dir");

	public static String getBrowserName() {
		return ConfigRead.getValue(baseDir + filePath, "browserName");
	}

	public static String getUrl() {
		// TODO Auto-generated method stub
		return ConfigRead.getValue(baseDir + filePath, "qa.login.url");
	}

	public static boolean isOnGrid() {
		// TODO Auto-generated method stub
		boolean b =  Boolean.parseBoolean(getValue(baseDir+filePath,"isOnGrid"));
        System.out.println("Value ========> "+b);

        return Boolean.parseBoolean(getValue(baseDir+filePath,"isOnGrid"));
	}

}
