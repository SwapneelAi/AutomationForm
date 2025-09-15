package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import drivers.DriverFactory;
import drivers.DriverManager;
import utils.ConfigReader;

//Parent for all Tests
/*
 * This is like your setup & cleanup crew. Opens browser before test, closes
 * after test. Reads config (browser type, URL).
 */
public class BaseTest {
	/*
	 * 1. Launch browser -> Initialize WebDriver using your FactoryDriver. 2.
	 * Configure browser -> (maximize window, timeouts, etc.). 3. Navigate to base
	 * URL (like app homepage).
	 */
	@Parameters({ "browser" })
	// @Parameters({"browser", "url"}) // URL comes from testng.xml
	@BeforeTest
	// public void setUp(String browser, String url) {
	public void setUp(String browser) {
		System.out.println("@BeforeTest: Launching browser: " + browser);
		// 1. Launch browser
		WebDriver driverRef = DriverFactory.createDriver(browser);
		DriverManager.setDriver(driverRef);
		// 2. Configure browser
		driverRef.manage().window().maximize();
		// 3. Navigate to base URL
		// Read URL from config.properties
		String baseUrl = ConfigReader.get("url");
		DriverManager.getDriver().get(baseUrl);

		// URL comes from testng.xml
		// DriverManager.getDriver().get(url);
	}

    @AfterTest
	public void tearDown() {
		// 4. Quit Browser
		if (DriverManager.getDriver() != null) {
			DriverManager.getDriver().quit();
			DriverManager.unload(); // remove from ThreadLocal to avoid memory leaks
            System.out.println("@AfterTest: Browser closed successfully.");
		}
	}
}
