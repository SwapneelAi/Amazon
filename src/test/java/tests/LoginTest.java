package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import driver.DriverManager;
import pages.LoginPage;
import utils.ExcelDataProvider;
import utils.ExcelUtility;

public class LoginTest extends BaseTest {

	// TC-01: Verify Amazon sign-in page loads
	@Test(description = "TC-01 - Verify sign-in page loads", groups = { "SMOKE", "REGRESSION" })
	public void verifySignInPageLoads() {
		LoginPage loginPage = new LoginPage(DriverManager.getDriver());
		loginPage.clickSignIn();
		Assert.assertTrue(loginPage.isSignInPageDisplayed(), "Sign-in page is not displayed => " + loginPage.isAmazonLogoDisplayed());
	}

	// TC-02: Verify Amazon logo is displayed
	@Test(description = "TC-02 - Verify Amazon logo", groups = { "SANITY", "REGRESSION" })
	public void verifyAmazonLogoDisplayed() {

		LoginPage loginPage = new LoginPage(DriverManager.getDriver());

		loginPage.clickSignIn();

		Assert.assertTrue(loginPage.isAmazonLogoDisplayed(), "Amazon logo is not displayed");
	}

	// TC-03: Verify mobile/email field label is displayed
	@Test(description = "TC-03 - Verify mobile/email field label", groups = { "SMOKE", "REGRESSION" })
	public void verifyMobileOrEmailFieldLabel() {

		LoginPage loginPage = new LoginPage(DriverManager.getDriver());

		loginPage.clickSignIn();

		Assert.assertTrue(loginPage.isMobileOrEmailFieldLabelDisplay(), "Mobile/email field label is not displayed");
	}

	// TC-04: Verify Continue button is displayed and enabled
	@Test(description = "TC-04 - Verify Continue button", groups = { "SMOKE", "REGRESSION" })
	public void verifyContinueButtonDisplayedAndEnabled() {

		LoginPage loginPage = new LoginPage(DriverManager.getDriver());

		loginPage.clickSignIn();

		Assert.assertTrue(loginPage.isContinueButtonDisplayed(), "Continue button is not displayed");

		Assert.assertTrue(loginPage.isContinueButtonEnabled(), "Continue button is not enabled");
	}

	// TC-05: Continue with valid registered email
	@Test(description = "TC-05 - Continue with valid registered email", dataProvider = "validEmailData", dataProviderClass = ExcelDataProvider.class, groups = {
			"SMOKE", "REGRESSION" })
	public void continueWithValidRegisteredEmail(String tcId, String testScenario, String email, String mobile,
			String testData, String expectedResult) {

		LoginPage loginPage = new LoginPage(DriverManager.getDriver());

		loginPage.clickSignIn();
		loginPage.enterMobileOrEmail(email);
		loginPage.clickContinue();

		// Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), "Password field is not displayed for the valid email");
		Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), "Pass Key field is not displayed for the valid email");
	}

	// TC-06: Continue with valid mobile number
	@Test(description = "TC-06 - Continue with valid mobile number", dataProvider = "validMobileData", dataProviderClass = ExcelDataProvider.class, groups = {
			"SMOKE", "REGRESSION" })
	public void continueWithValidMobileNumber(String mobile) {

		LoginPage loginPage = new LoginPage(DriverManager.getDriver());

		loginPage.clickSignIn();
		loginPage.enterMobileOrEmail(mobile);
		loginPage.clickContinue();

		// Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), "Password field is not displayed for the valid mobile number");
		Assert.assertTrue(loginPage.isPassKeyDisplay(), "Pass Key field is not displayed for the valid email");
	}

	// TC-07: Verify behavior when input field is blank
	@Test(description = "TC-07 - Verify behavior when input field is blank", groups = { "SANITY", "REGRESSION" })
	public void verifyBlankEmailMobileValidation() {

		LoginPage loginPage = new LoginPage(DriverManager.getDriver());

		loginPage.clickSignIn();
		loginPage.enterMobileOrEmail("");
		loginPage.clickContinue();

		boolean actualResult = loginPage.getBlankInputValidationMessage();

		System.out.println("Input field displayed: " + actualResult);

		Assert.assertTrue(actualResult,
				"Email/mobile input field is not displayed after clicking Continue with blank input");
	}

	// TC-08: Verify invalid email format
	@Test(description = "TC-08 - Verify invalid email format", groups = { "SANITY", "REGRESSION" })
	public void verifyInvalidEmailFormat() throws IOException {

		Object[][] data = ExcelUtility.getTestDataByTCID("TC-08");

		Assert.assertTrue(data.length > 0, "TC-08 test data was not found in Excel");

		String invalidEmail = (String) data[0][2];
		String expectedResult = (String) data[0][5];

		LoginPage loginPage = new LoginPage(DriverManager.getDriver());

		loginPage.clickSignIn();
		loginPage.enterMobileOrEmail(invalidEmail);
		loginPage.clickContinue();

		String actualMessage = loginPage.getInvalidInputValidationMessage();

		Assert.assertEquals(actualMessage, expectedResult, "Invalid email validation message does not match");
	}

	// TC-09: Verify email without a valid domain
	@Test(description = "TC-09 - Verify email without valid domain", groups = { "SANITY", "REGRESSION" })
	public void verifyEmailWithoutValidDomain() {
		String emailWithoutDomain;
		try {
			Object[][] data = ExcelUtility.getTestDataByTCID("TC-09");
			Assert.assertTrue(data.length > 0, "TC-09 test data was not found in Excel");
			emailWithoutDomain = (String) data[0][2];
		} catch (Exception e) {
			throw new RuntimeException("Unable to read TC-09 data from Excel", e);
		}

		LoginPage loginPage = new LoginPage(DriverManager.getDriver());

		loginPage.clickSignIn();
		loginPage.enterMobileOrEmail(emailWithoutDomain);
		loginPage.clickContinue();

		String actualMessage = loginPage.getInvalidInputValidationMessage();
		String expectedMessage = "Invalid email address";
		Assert.assertEquals(actualMessage, expectedMessage, "Invalid email address validation message does not match");
	}
}