package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EnterAccountInformationPage extends BasePage {

	// Constructor
	public EnterAccountInformationPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	// Locators
	@FindBy(css = "input[id='id_gender1']")
	private WebElement titleMrField;

	@FindBy(css = "input[id='id_gender2']")
	private WebElement titleMrsField;

	// Account Info
	@FindBy(xpath = "//input[@data-qa='password']")
	private WebElement passwordField;

	// date of birth
	@FindBy(xpath = "//select[@data-qa='days']")
	private WebElement daysDropdown;

	@FindBy(xpath = "//select[@data-qa='months']")
	private WebElement monthDropdown;

	@FindBy(xpath = "//select[@data-qa='years']")
	private WebElement yearDropdown;

	@FindBy(xpath = "//input[@type='checkbox' and @name='newsletter']")
	private WebElement newsletterCheckbox;

	@FindBy(xpath = "//input[@type='checkbox' and @name='optin']")
	private WebElement offersCheckbox;

	// Address Information
	@FindBy(xpath = "//input[@data-qa='first_name']")
	private WebElement firstNameField;

	@FindBy(xpath = "//input[@data-qa='last_name']")
	private WebElement lastNameField;

	@FindBy(xpath = "//input[@data-qa='company']")
	private WebElement companyField;

	@FindBy(xpath = "//input[@data-qa='address']")
	private WebElement address1Field;

	@FindBy(xpath = "//input[@data-qa='address2']")
	private WebElement address2Field;

	@FindBy(xpath = "//select[@data-qa='country']")
	private WebElement countryField;

	@FindBy(css = "input[data-qa='state']")
	private WebElement stateField;

	@FindBy(css = "input[data-qa='city']")
	private WebElement cityField;

	@FindBy(css = "input[data-qa='zipcode'][id='zipcode']")
	private WebElement zipCodeField;

	@FindBy(css = "input[data-qa='mobile_number']")
	private WebElement mobileNumberField;

	@FindBy(css = "button[data-qa='create-account']")
	private WebElement createAccountButton;

	// ===== Actions =====
	// title
	public void title(String title) {
		if (title.equalsIgnoreCase("Mr")) {
			System.out.println("======================= Select Title ===============");
			click(titleMrField);
		} else {
			click(titleMrsField);
		}
	}

	public void enterPassword(String password) {
		waitForVisibility(passwordField);
		passwordField.sendKeys(password);
	}

	// --- Date of Birth ---
//	public void selectDay(String day) {
//		Select select = new Select(daysDropdown);
//		select.selectByVisibleText(day);
//	}
//	
//	public void selectMonth(String month) {
//		Select select = new Select(monthDropdown);
//		select.selectByVisibleText(month);
//	}
//	
//	public void selectYear(String year) {
//		Select select = new Select(yearDropdown);
//		select.selectByVisibleText(year);
//	}

	public void selectDateOfBirth(String day, String month, String year) {
		new Select(daysDropdown).selectByVisibleText(day);
		new Select(monthDropdown).selectByVisibleText(month);
		new Select(yearDropdown).selectByVisibleText(year);
	}

	// --- Checkboxes ---
	public void subscribeNewsletter(boolean subscribe) {
		if (subscribe && !newsletterCheckbox.isSelected()) {
			click(newsletterCheckbox);
		}
	}

	public void receiveOffers(boolean receive) {
		if (receive && !offersCheckbox.isSelected()) {
			click(offersCheckbox);
		}
	}

	// --- Address Info ---
	public void enterFirstName(String firstName) {
		System.out.println("Filling first name: " + firstName);
		type(firstNameField, firstName);
	}

	public void enterLastName(String lastName) {
		System.out.println("Filling last Name: " + lastName);
		type(lastNameField, lastName);
	}

	public void enterCompany(String company) {
		type(companyField, company);
	}

	public void enterAddress1(String address1) {
		type(address1Field, address1);
	}

	public void enterAddress2(String address2) {
		type(address2Field, address2);
	}

	public void enterCountry(String country) {
		new Select(countryField).selectByVisibleText(country);
	}

	public void enterState(String state) {
		type(stateField, state);
	}

	public void enterCity(String city) {
		type(cityField, city);
	}

	public void enterZipCode(String zipCode) {
		type(zipCodeField, zipCode);
	}

	public void enterMobileNumber(String mobileNumber) {
		type(mobileNumberField, mobileNumber);
	}

	public void createAccountButton() {
		createAccountButton.click();
	}

//	===== Method to switch to alert, get text and accept =====
	public String handlePopupAfterAccountCreationPasswordChange() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 // Wait until alert is present
		//JavascriptExecutor js = (JavascriptExecutor)driver;
		//js.executeScript("Pressed to the popup", "");
		//Alert alert = driver.switchTo().alert();	
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
     	String alerttext = alert.getText(); // Get alert text (for validation)
        System.out.println("Alert Text: " + alert.getText()); // read popup text
		//System.out.println(alert.getText());
		driver.switchTo().alert().accept(); // presss ok
	//	System.out.println("Alert sccepted successfully");
		 return alerttext;
	}
	

	// One-method for all account info
	public void enterAccountInformation(String title, String password, String day, String month, String year,
			boolean subscribe, boolean receive, String firstName, String lastName, String company, String address1,
			String address2, String country, String state, String city, String zipCode, String mobileNumber) {
		// Title (Mr/Mrs)
		title(title);
		// Password
		enterPassword(password);
		// Date of Birth
		selectDateOfBirth(day, month, year);
		// Checkboxes
		subscribeNewsletter(subscribe);
		receiveOffers(receive);
		// Address Information
		enterFirstName(firstName);
		enterLastName(lastName);
		enterCompany(company);
		enterAddress1(address1);
		enterAddress2(address2);

		// Country (this is a dropdown, so better to use Select instead of type)
		new Select(countryField).selectByVisibleText(country);

		enterState(state);
		enterCity(city);
		enterZipCode(zipCode);
		enterMobileNumber(mobileNumber);

		// Finally click on Create Account
		createAccountButton();

	}
}
