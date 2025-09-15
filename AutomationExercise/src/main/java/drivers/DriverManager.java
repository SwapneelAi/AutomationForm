package drivers;

import org.openqa.selenium.WebDriver;

public class DriverManager {
	/*
	 * 1. Use ThreadLocal
	 * 2. Getters & Setters
	 * 3. Remove Driver
	 */
	/* We have to create --> Shared WebDriver instance
	 * ThreadLocal<T> --> stores a separate copy of a variable for each thread.
	 * you store the driver in a ThreadLocal<WebDriver> variable. 
	 * This means:
	 * Thread 1 → has its own ChromeDriver.
	 * Thread 2 → has its own FirefoxDriver.
	 * They both live in the same variable name driver, but each is completely independent.
	 */
	// Instance of Webdriver with ThreadLocal
	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	// 1. Setter
	public static void setDriver(WebDriver driverReference) {
		driver.set(driverReference);
	}
	
	// 2. Getter
	public static WebDriver getDriver() {
		return driver.get();
	}
	
	// 3. Remove Driver
	public static void unload() {
		driver.remove();
	}
	
//	// Remove Driver
//	public static void RemoveDriver() {
//		if(driver != null) {
//			driver.get().quit();
//			driver = null;
//		}
//	}
}