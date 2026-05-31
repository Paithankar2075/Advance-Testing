package com.att13dec.drivermanager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

	static WebDriver driver;

	public WebDriver initBrowser(String browserName) {
		if (browserName.equals("Chrome")) {

			driver = new ChromeDriver();
		} else {
			driver = new FirefoxDriver();
		}

		return driver;

	}
	
	public static WebDriver getDriver()
	{
		return driver;
	}
	
	
	
	

}
