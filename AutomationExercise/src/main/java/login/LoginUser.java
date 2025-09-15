package login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pages.BasePage;

public class LoginUser extends BasePage {

	// Constructor
	public LoginUser(WebDriver driver) {
		super(driver);
		/*
		 * What PageFactory.initElements(driver, this); does It looks inside your page
		 * class (the this) Finds all the fields annotated with @FindBy Uses the given
		 * driver to locate those elements in the DOM Assigns them to the fields
		 */
		PageFactory.initElements(driver, this);
	}

	// Locators
	@FindBy(xpath = "//h2[text()='Login to your account']")
	private WebElement loginToYourAccountText;

	@FindBy(css = "input[data-qa='login-email']")
	private WebElement loginEmailField;

	@FindBy(css = "input[data-qa='login-password']")
	private WebElement loginPasswordField;

	@FindBy(css = "button[data-qa='login-button']")
	private WebElement loginButton;

	@FindBy(xpath = "//a[contains(text(),'Logged in as')]")
	private WebElement loggedInAsText;

	@FindBy(css = "a[href='/delete_account']")
	private WebElement deleteAccountButton;

	@FindBy(xpath = "//b[text()='Account Deleted!']")
	private WebElement accountDeletedText;

	// Actions
	public boolean isLoginPageVisible() {
		return waitForVisibility(loginToYourAccountText).isDisplayed();
	}

	public void enterCredentials(String email, String password) {
		type(loginEmailField, email);
		type(loginPasswordField, password);
	}

	public void clickLoginButton() {
		loginButton.click();
	}

	public String getLoggedInAsText() {
		return waitForVisibility(loggedInAsText).getText();
	}

	public void deleteAccountButton() {
		deleteAccountButton.click();
	}

	public boolean isAccountDeletedVisible() {
        return waitForVisibility(accountDeletedText).isDisplayed();
	}
}