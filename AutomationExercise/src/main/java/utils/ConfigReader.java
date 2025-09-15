package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	/*
	 * Properties is a special class in Java (java.util.Properties).
	 * It is a subclass of Hashtable (a type of map).
	 * It stores key–value pairs (both as Strings).
	 * Ex:Properties
	 * url=https://automationexercise.com
	 * browser=chrome
	 * username=Admin
	 * password=Admin@321
	 */
	public static Properties properties = new Properties();
	
	static {
		try {
			//It is used to read data from a file in the form of raw bytes (not characters).
			FileInputStream fs = new FileInputStream("src/main/resources/config.properties");
			properties.load(fs);
		}catch(IOException e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to load config.properties file");
		}
	}

	public static String get(String key) {
		return properties.getProperty(key);
	}
}
/*
 * Example: after load(fs):
 * properties.getProperty("url");     // "https://automationexercise.com"
 * properties.getProperty("browser"); // "chrome"
 */