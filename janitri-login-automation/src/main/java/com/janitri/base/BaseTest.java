package com.janitri.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.HashMap;
import java.util.Map;

public class BaseTest {
	protected WebDriver driver;

	@BeforeMethod
	public void setUp() {
		WebDriverManager.chromedriver().setup();

		// Allow notifications automatically
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		// 1 = Allow
		prefs.put("profile.default_content_setting_values.notifications", 1);
		options.setExperimentalOption("prefs", prefs);

		// fixed Chrome profile (use unique folder)
		options.addArguments("user-data-dir=C:/SeleniumProfile");

		driver = new ChromeDriver(options);

		// To maximize and open the site
		driver.manage().window().maximize();
		driver.get("https://dev-dash.janitri.in");
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
