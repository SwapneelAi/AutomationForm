package tests;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import drivers.DriverManager;
import pages.EnterAccountInformationPage;

public class EnterAccountInformationTest extends BaseTest {

	@Test
	@Parameters({ "name", "emailAddress", "title", "password", "day", "month", "year", "subscribe", "receive",
			"firstname", "lastname", "company", "address1", "address2", "country", "state", "city", "zipcode",
			"mobile" })
	public void enterAccountInfo(String name, String emailAddress, String title, String password, String day,
			String month, String year, String subscribe, String receive, String firstname, String lastname,
			String company, String address1, String address2, String country, String state, String city, String zipcode,
			String mobile) throws InterruptedException {
		
		System.out.println("========================== EnterAccountInformationTest =====================");

		boolean subscribeFlag = Boolean.parseBoolean(subscribe);
		boolean receiveFlag = Boolean.parseBoolean(receive);

//		Thread.sleep(2000);
		
		// Step 1: Fill Signup form (Name + Email + Click Signup)
//		NewUserSignUpPage newUserSignUpPage = new NewUserSignUpPage(DriverManager.getDriver());
//		newUserSignUpPage.newUserSignUp(name, emailAddress);
		
		Thread.sleep(2000);

		// Step 2: Enter Account Information
		EnterAccountInformationPage enterAccountInformationPage = new EnterAccountInformationPage(
				DriverManager.getDriver());
		enterAccountInformationPage.enterAccountInformation(title, password, day, month, year, subscribeFlag,
				receiveFlag, firstname, lastname, company, address1, address2, country, state, city, zipcode, mobile);
		
//	    // Step 3: Handle JS Alert (call the method from page class)
		String alertText = enterAccountInformationPage.handlePopupAfterAccountCreationPasswordChange();
		System.out.println("Alert Text captured in test: " + alertText);
		

		// 4. Assertion (basic validation)
		// Example: Verify that after account creation, you are redirected
		// to "ACCOUNT CREATED!" confirmation page
		try {
			Thread.sleep(2000); // Replace with WebDriverWait in real framework
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		String expectedUrl = "https://automationexercise.com/account_created";
		String actualUrl = DriverManager.getDriver().getCurrentUrl();

		Assert.assertEquals(actualUrl, expectedUrl, "Account creation failed or URL mismatch!");
	}
}
