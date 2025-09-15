package tests;

import org.openqa.selenium.StaleElementReferenceException;
import org.testng.Assert;
import org.testng.annotations.Test;

import drivers.DriverManager;
import pages.ContinuePage;

public class ContinueTest extends BaseTest {
	@Test
	public void clickContinueButton() {
		// 1. Create Object
		ContinuePage continuePage = new ContinuePage(DriverManager.getDriver());
		continuePage.clickContinueButton();

		// Assertion verify navigation
		String currentUrl = DriverManager.getDriver().getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("account_created") || currentUrl.contains("home"),
				"Continue button did not redirect to expected page.");
	}

	@Test
	public void verifyLoggedInUser() {
		ContinuePage continuePage = new ContinuePage(DriverManager.getDriver());
		String actualUsername = continuePage.checkLoggedAsSwapneel();
		System.out.println("Logged in as: " + actualUsername);
		Assert.assertTrue(actualUsername.contains("Swapneel"), "Username Mismatch");
	}

	@Test
	public void deleteAccountTest() {
		ContinuePage continuePage = new ContinuePage(DriverManager.getDriver());
		continuePage.deleteAccount();

		// Assertion verify navigation
		String currentUrl = DriverManager.getDriver().getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("delete_account") || currentUrl.contains("account_deleted"),
		        "Account deletion was not successful!");
	}
	
	@Test
	public void clickContinueButtonAfterAccountDelete() {
	    ContinuePage continuePage = new ContinuePage(DriverManager.getDriver());

	    // Delete account first
	    continuePage.deleteAccount();

	    // Click Continue after deletion
	    continuePage.clickContinueButtonAfterAccountDelete();

	    // Assert redirection to home page
	    String currentUrl = DriverManager.getDriver().getCurrentUrl();
	    Assert.assertTrue(currentUrl.contains("automationexercise.com"),
	            "User was not redirected to home page after account deletion!");
	}
}
