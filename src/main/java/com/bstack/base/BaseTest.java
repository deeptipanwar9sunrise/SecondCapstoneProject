package com.bstack.base;

import java.io.IOException;
import java.time.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.bstack.factory.WebDriverFactory;
import com.bstack.utils.ConfigReader;

public class BaseTest {
	public WebDriver driver;
	public ConfigReader config;
	
	public static final Logger log = LogManager.getLogger(BaseTest.class);
	@BeforeMethod
	public void setup() throws IOException {
		config = new ConfigReader();
		driver = WebDriverFactory.initDriver(config.getBrowser());
		log.info("Open application URL");
		driver.get(config.getBaseUrl());
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitWait()));
	 
	}
	@AfterMethod
	public void tearDown() {
		log.info("closing browser");
		if (driver != null) {
			driver.quit();
		}
	}

}
