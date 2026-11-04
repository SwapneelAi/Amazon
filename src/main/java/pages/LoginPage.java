package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

	// Locators
	private By signInButton = By.id("nav-link-accountList");
	private By amazonLogo = By.xpath("//i[@aria-label='Amazon']");
	private By mobileEmailField = By.id("ap_email_login");
	private By continueButton = By.className("a-button-input");
	private By passwordField = By.xpath("//input[@id='ap_password']");
	private By invalidEmailAddress = By.id("invalid-email-alert");
	private By emailMobileLabel = By.xpath("//p[@class='a-spacing-micro a-text-bold']");
	private By passKey = By.xpath("//h1[normalize-space()='Use your passkey']");

	// Constructor
	public LoginPage(WebDriver driver) {
		super(driver);
	}

	// Click the sign-in button
	public void clickSignIn() {
		click(signInButton);
	}

	// Verify Amazon logo
	public boolean isLogoDisplayed() {
		return isDisplayed(amazonLogo);
	}

	// Verify sign-in page URL
	public boolean isSignInPageLoaded() {
		String currentUrl = driver.getCurrentUrl();
		System.out.println("Current URL: " + currentUrl);
		boolean pageLoaded = currentUrl.contains("/ap/signin");
		System.out.println("Sign-in URL matched: " + pageLoaded);
		return pageLoaded;
	}

	// Verify mobile/email field
	public boolean isMobileEmailFieldDisplayed() {
		return isDisplayed(mobileEmailField);
	}

	// Get mobile/email field placeholder
	public String getMobileOrEmailLabel() {
		return getAttribute(mobileEmailField, "placeholder");
	}

	// Verify Continue button is displayed
	public boolean isContinueButtonDisplayed() {
		return isDisplayed(continueButton);
	}

	// Verify Continue button is enabled
	public boolean isContinueButtonEnabled() {
		return driver.findElement(continueButton).isEnabled();
	}

	// Enter mobile number or email
	public void enterMobileOrEmail(String value) {
		type(mobileEmailField, value);
	}

	// Click Continue
	public void clickContinue() {
		click(continueButton);
	}

	// Verify password field
	public boolean isPasswordFieldDisplayed() {
		return isDisplayed(passwordField);
	}
	
	// 
	public boolean isPassKeyDisplay() {
		return isDisplayed(passKey);
	}

	// Enter sign-in password
	public void enterSignInPassword(String password) {
		type(passwordField, password);
	}

	// Verify mobile/email field remains displayed after blank input
	public boolean isBlankInputValidationDisplayed() {
		return isDisplayed(mobileEmailField);
	}

	// Get invalid input validation message
	public String getInvalidInputValidationMessage() {
		return getText(invalidEmailAddress);
	}

	// Existing alias
	public String getValidationMessage() {
		return getInvalidInputValidationMessage();
	}

	// Existing alias used by TC-01
	public boolean isSignInPageDisplayed() {
		return isSignInPageLoaded();
	}

	// Existing alias used by TC-02
	public boolean isAmazonLogoDisplayed() {
		return isLogoDisplayed();
	}

	// Existing method used by TC-07
	public boolean getBlankInputValidationMessage() {
		return isBlankInputValidationDisplayed();
	}

	// Verify mobile/email label is displayed
	public boolean isMobileOrEmailFieldLabelDisplay() {
		return isDisplayed(emailMobileLabel);
	}
}