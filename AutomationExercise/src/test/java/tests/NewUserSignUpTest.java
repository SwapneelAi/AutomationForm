package tests;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import drivers.DriverManager;
import pages.HomePage;
import pages.NewUserSignUpPage;

public class NewUserSignUpTest extends BaseTest {

	@Test
	@Parameters({ "name", "emailAddress" })
	public void fillNewUserSignup(String name, String emailAddress) {
		// 1. Open HomePage
		HomePage homePage = new HomePage(DriverManager.getDriver());
		homePage.clickSignupLoginLink();

		// 2. Fill Signup Form
		NewUserSignUpPage newUserSignUpPage = new NewUserSignUpPage(DriverManager.getDriver());
		newUserSignUpPage.newUserSignUp(name, emailAddress);

		// 3. Assertion to verify navigation to signup page
		String currentUrl = DriverManager.getDriver().getCurrentUrl();
		Assert.assertTrue(currentUrl.toLowerCase().contains("signup"),
				"User was not navigated to Signup page. Actual: " + currentUrl);
	}
}
