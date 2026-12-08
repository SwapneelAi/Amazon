package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import constants.Constants;
import driver.DriverFactory;
import driver.DriverManager;

public class BaseTest {

	// @BeforeMethod(alwaysRun = true)
	// public void setUp() {
	/*
	 * System.out.println("========== SETUP STARTED ==========");
	 * 
	 * WebDriver driver = DriverFactory.createDriver(Constants.CHROME); if (driver
	 * == null) { throw new RuntimeException("DriverFactory returned null"); }
	 * DriverManager.setDriver(driver);
	 * 
	 * System.out.println("Current Thread: " + Thread.currentThread().getName());
	 * System.out.println("Created Driver: " + driver);
	 * System.out.println("Stored Driver: " + DriverManager.getDriver());
	 * 
	 * if (DriverManager.getDriver() == null) { throw new
	 * RuntimeException("DriverManager returned null"); }
	 * DriverManager.getDriver().manage().window().maximize();
	 * DriverManager.getDriver().get(Constants.AMAZON_URL);
	 * 
	 */

	@BeforeMethod(alwaysRun = true)
	public void setUp() {

		System.out.println("========== SETUP STARTED ==========");

		// Read browser from Jenkins environment variable
		String browserName = System.getenv("BROWSER");

		// Default browser when running locally
		if (browserName == null || browserName.trim().isEmpty()) {
			browserName = Constants.CHROME;
		}

		WebDriver driver = DriverFactory.createDriver(browserName);

		if (driver == null) {
			throw new RuntimeException("DriverFactory returned null");
		}

		DriverManager.setDriver(driver);

		System.out.println("Current Thread: " + Thread.currentThread().getName());
		System.out.println("Selected Browser: " + browserName);
		System.out.println("Created Driver: " + driver);
		System.out.println("Stored Driver: " + DriverManager.getDriver());

		if (DriverManager.getDriver() == null) {
			throw new RuntimeException("DriverManager returned null");
		}

		DriverManager.getDriver().manage().window().maximize();
		DriverManager.getDriver().get(Constants.AMAZON_URL);
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		DriverManager.quitDriver();
	}
}