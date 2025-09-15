package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage{

	// Constructor
	public HomePage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	// Locators
	@FindBy(xpath="//a[@href='/login']")
	private WebElement signupLoginLinkField;
	
	// Action 
	// Click Signup/Login
	public void clickSignupLoginLink() {
		click(signupLoginLinkField);
	}
}