package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import drivers.DriverManager;
import pages.HomePage;

/*
 * This test class checks Signup/Login Link funcationality
 * It extends BaseTest (so browser setup & teardown are already handled there).
 */
public class HomeTest extends BaseTest {
	@Test
	public void PressSignupLoginLink() {
		// 1. Create HomePage object
		HomePage homePage = new HomePage(DriverManager.getDriver());
		homePage.clickSignupLoginLink();

		// Assertion to check navigation
		String currentUrl = DriverManager.getDriver().getCurrentUrl();
		System.out.println("HomeTest URL: " + currentUrl); // debug
		Assert.assertTrue(currentUrl.toLowerCase().contains("/login"),
				"Navigation failed! Expected URL to contain 'login'. Actual: " + currentUrl);
	}

}