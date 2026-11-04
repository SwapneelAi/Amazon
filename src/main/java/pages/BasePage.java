package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// BasePage contains common Selenium operations
// reused by different page classes.
public class BasePage {

	protected WebDriver driver;
	private WebDriverWait wait;

	// Constructor
	protected BasePage(WebDriver driver) {

		if (driver == null) {
			throw new IllegalArgumentException("WebDriver is null. Check BaseTest.setUp() and DriverManager.");
		}

		this.driver = driver;

		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	// Click an element after it becomes clickable
	protected void click(By locator) {

		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

	// Enter text after the element becomes visible
	protected void type(By locator, String value) {

		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(value);
	}

	// Get visible text from an element
	protected String getText(By locator) {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
	}

	// Get an attribute from an element
	protected String getAttribute(By locator, String attribute) {

		return wait.until(ExpectedConditions.presenceOfElementLocated(locator)).getAttribute(attribute);
	}

	// Verify an element is displayed
	protected boolean isDisplayed(By locator) {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
	}
}