package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewUserSignUpPage extends BasePage {

	// Constructor
	public NewUserSignUpPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	// Locators
	@FindBy(xpath = "//input[@data-qa='signup-name']")
	private WebElement nameField;

	@FindBy(xpath = "//input[@data-qa='signup-email']")
	private WebElement emailAddressField;

	@FindBy(xpath = "//button[@data-qa='signup-button']")
	private WebElement signupButtonField;

	// Actions
	// enter name
	public void enterName(String name) {
		waitForVisibility(nameField);
		nameField.clear();
		nameField.sendKeys(name);
	}

	// enter email address
	public void enterEmailAdress(String email) {
		waitForVisibility(emailAddressField);
		emailAddressField.clear();
		emailAddressField.sendKeys(email);
	}

	// click signup button
	public void clickSignupButton() {
		waitForClickable(signupButtonField);
		click(signupButtonField);
	}

	// one-shot
	public void newUserSignUp(String name, String email) {
		enterName(name);
		enterEmailAdress(email);
		clickSignupButton();
	}
}