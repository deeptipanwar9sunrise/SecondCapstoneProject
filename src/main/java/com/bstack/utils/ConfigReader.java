package com.bstack.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	Properties prop;

	public ConfigReader() throws IOException {

		try {
			prop = new Properties();
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/resources/config.properties");
			prop.load(fis);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public String getBrowser() {
		return prop.getProperty("browser");
	}

	public String getBaseUrl() {
		return prop.getProperty("baseUrl");

	}

	public int getImplicitWait() {
		return Integer.parseInt(prop.getProperty("implicitWait"));
	}
}
