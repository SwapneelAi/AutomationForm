package loginTest;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import drivers.DriverManager;
import login.LoginUser;
import pages.HomePage;
import tests.BaseTest;

public class LoginUserTest extends BaseTest {
	@Test
	@Parameters({ "loginEmail", "loginPassword" })
	public void loginAndDeleteAccount(String loginEmail, String loginPassword) {
		System.out.println("==== Running LoginAndDeleteAccountTest ====");
		/*
		 * Step 1 = Launch browser and Step 2 = Navigate to URL. Already handled
		 * automatically in your BaseTest (inside @BeforeMethod):
		 */
		// 3. Verify Home Page
		String currentUrl = DriverManager.getDriver().getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("automationexercise.com"), 
				"Home Page is NOT visible! Current URL: "+ currentUrl);
		
		// 4. Click signUp/Login
		HomePage homePage = new HomePage(DriverManager.getDriver());
		homePage.clickSignupLoginLink();
		
		// Step 5: Verify login page
		LoginUser loginUser = new LoginUser(DriverManager.getDriver());
		Assert.assertTrue(loginUser.isLoginPageVisible(), "'Login to your account' is not visible!");
		// Step 6: Enter email + password
		loginUser.enterCredentials(loginEmail, loginPassword);
		
		// Step 7: Click login
		loginUser.clickLoginButton();
		
		// Step 8: Verify logged in
		String loggedInAs = loginUser.getLoggedInAsText();
		Assert.assertTrue(loggedInAs.contains("Swapneel"), "User is NOT logged in!");
		
		// Step 9: Delete account
		loginUser.deleteAccountButton();
		
		// Step 10: Verify deleted
		Assert.assertEquals(loginUser.isAccountDeletedVisible(), "'ACCOUNT DELETED!' is not visible!");
	}
}