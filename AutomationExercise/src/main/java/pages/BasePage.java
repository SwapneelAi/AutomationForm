package pages;

import java.time.Duration;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//Instead of writing driver.findElementBy(...) again and again in each page class
//we write reusable code here
public class BasePage {
    // WebDriver instance (shared by all page classes that extend BasePage)
    protected WebDriver driver;
    protected WebDriverWait wait;

    // constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // explicit wait
    }

    // wait element (By locator) to be visible
    public WebElement waitForVisibility(By locator) {
        System.out.println("===== BasePage:waitForVisibility(By) =====");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // wait element (WebElement) to be visible
    public WebElement waitForVisibility(WebElement element) {
        System.out.println("===== BasePage:waitForVisibility(WebElement) =====");
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    // Wait until element is clickable
    protected void waitForClickable(WebElement element) {
        System.out.println("===== BasePage:waitForClickable =====");
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    // Clicks on an element with stale element retry
    public void click(WebElement element) {
        System.out.println("===== BasePage:click =====");
        int retries = 2;
        for (int i = 0; i < retries; i++) {
            try {
                waitForClickable(element);
                element.click();
                return;
            } catch (StaleElementReferenceException e) {
                System.out.println("Stale element, retrying click... attempt " + (i + 1));
            }
        }
        throw new RuntimeException("Element could not be clicked due to StaleElementReferenceException");
    }

    // Type text into input field with retry
    public void type(WebElement element, String text) {
        System.out.println("===== BasePage:type =====");
        int retries = 2;
        for (int i = 0; i < retries; i++) {
            try {
                WebElement visibleElement = waitForVisibility(element);
                visibleElement.clear();
                visibleElement.sendKeys(text);
                return;
            } catch (StaleElementReferenceException e) {
                System.out.println("Stale element, retrying type... attempt " + (i + 1));
            }
        }
        throw new RuntimeException("Could not type into element due to StaleElementReferenceException");
    }
}
