package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ContinuePage extends BasePage{
	// Constructor
	public ContinuePage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	// Locators
	// Continue Button
	@FindBy(css="a[data-qa='continue-button']")
	private WebElement continueButtonField;
	
	// check logged in as swapneel
	@FindBy(xpath="//a[contains(text(),'Logged in as')]")
	private WebElement checkLoggedAsSwapneelField;
			
	// Delete Account
	@FindBy(css="a[href='/delete_account']")
	private WebElement deleteAccountField;
	
	// again continue
	@FindBy(xpath="//a[contains(@class,'btn') and contains(@class,'btn-primary') and text()='Continue']")
	private WebElement continueButtonAfterDeleteAccountField;
	
	
//	No need separate field for continue button use reuse
//	@FindBy(xpath="//a[contains(@data-qa,'continue-button')]")
//	private WebElement continueAfterDeleteAccountField;
	
	// Action
	public void clickContinueButton() {
		click(continueButtonField);
	}
	
	public String checkLoggedAsSwapneel() {
		return checkLoggedAsSwapneelField.getText();
	}
	
	public void deleteAccount() {
		click(deleteAccountField);
	}
	
	// Click Continue after deletion (handles stale element)
    public void clickContinueButtonAfterAccountDelete() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(continueButtonField)).click();
        } catch (StaleElementReferenceException e) {
            System.out.println("Retry clicking Continue after deletion...");
            wait.until(ExpectedConditions.elementToBeClickable(continueButtonField)).click();
        }
    }
    


	
}