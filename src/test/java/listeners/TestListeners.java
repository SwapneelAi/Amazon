package listeners;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import driver.DriverManager;
import report.ExtentManager;

public class TestListeners implements ITestListener {

	// Shared ExtentReports instance
	private final ExtentReports extent = ExtentManager.getExtentReports();

	// Each thread gets its own ExtentTest reference
	private final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	// TEST START
	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getDescription();
		// Use method name if the test has no description
		if (testName == null || testName.trim().isEmpty()) {
			testName = result.getMethod().getMethodName();
		}
		System.out.println();
		System.out.println("==============================================");
		System.out.println("TEST STARTED : " + testName);
		System.out.println("==============================================");

		// Create a report entry for this test on this thread
		ExtentTest extentTest = extent.createTest(testName);
		// Store the entry for the current thread
		test.set(extentTest);
		extentTest.info("Test Started");
	}

	// TEST PASS
	@Override
	public void onTestSuccess(ITestResult result) {

		String testName = result.getMethod().getDescription();
		System.out.println("TEST PASSED  : " + testName);
		ExtentTest extentTest = test.get();

		if (extentTest != null) {
			extentTest.pass("Test Passed");
		}
		test.remove();
	}

	// TEST FAILURE

	@Override
	public void onTestFailure(ITestResult result) {

		String testName = result.getMethod().getDescription();

		if (testName == null || testName.trim().isEmpty()) {
			testName = result.getMethod().getMethodName();
		}

		System.out.println("TEST FAILED : " + testName);
		System.out.println("FAILURE REASON:");

		if (result.getThrowable() != null) {
			result.getThrowable().printStackTrace();
		}

		ExtentTest extentTest = test.get();

		// Capture screenshot when the test fails
		String screenshotPath = captureScreenshot(result);

		if (extentTest != null) {
			extentTest.fail("Test Failed");

			if (result.getThrowable() != null) {
				extentTest.fail(result.getThrowable());
			}

			// Attach screenshot to ExtentReport
			if (screenshotPath != null) {
				try {
					extentTest.addScreenCaptureFromPath(screenshotPath);
				} catch (Exception e) {
					System.out.println("Could not attach screenshot to ExtentReport: " + e.getMessage());
				}
			}
		}

		test.remove();
	}

	/*
	 * @Override public void onTestFailure(ITestResult result) { WebDriver driver =
	 * DriverManager.getDriver(); // use your own accessor try { Path dir =
	 * Path.of("test-output", "debug"); Files.createDirectories(dir); String name =
	 * result.getName() + "_" + System.currentTimeMillis();
	 * 
	 * File shot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	 * Files.copy(shot.toPath(), dir.resolve(name + ".png"));
	 * 
	 * Files.writeString(dir.resolve(name + ".html"), driver.getPageSource());
	 * 
	 * System.out.println("FAIL URL   : " + driver.getCurrentUrl());
	 * System.out.println("FAIL TITLE : " + driver.getTitle()); } catch (Exception
	 * e) { System.out.println("Could not capture debug info: " + e.getMessage()); }
	 * }
	 */

	// TEST SKIPPED
	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getDescription();
		System.out.println("TEST SKIPPED : " + testName);
		ExtentTest extentTest = test.get();

		if (extentTest != null) {
			extentTest.skip("Test Skipped");
			if (result.getThrowable() != null) {
				extentTest.skip(result.getThrowable());
				result.getThrowable().printStackTrace();
			}
		}
		test.remove();
	}

	// TEST EXECUTION FINISHED
	@Override
	public void onFinish(ITestContext context) {
		// Flush the shared report after the context finishes
		extent.flush();
	}

	private String captureScreenshot(ITestResult result) {

		WebDriver driver = DriverManager.getDriver();

		if (driver == null) {
			System.out.println("Screenshot not captured: WebDriver is null.");
			return null;
		}

		try {
			// Create the screenshot folder
			Path screenshotDir = Path.of("test-output", "screenshots");
			Files.createDirectories(screenshotDir);

			// Create a unique filename safe for parallel tests
			String testName = result.getMethod().getMethodName().replaceAll("[^a-zA-Z0-9-_]", "_");

			String fileName = testName + "_" + Thread.currentThread().getId() + "_" + System.currentTimeMillis()
					+ ".png";

			Path screenshotPath = screenshotDir.resolve(fileName);

			// Capture and save the screenshot
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			Files.copy(screenshot.toPath(), screenshotPath, StandardCopyOption.REPLACE_EXISTING);
			System.out.println("Screenshot saved: " + screenshotPath.toAbsolutePath());

			return screenshotPath.toAbsolutePath().toString();

		} catch (IOException | org.openqa.selenium.WebDriverException e) {
			System.out.println("Could not capture screenshot: " + e.getMessage());
			return null;
		}
	}

	/*
	 * // Get ExtentReports object from ExtentManager private ExtentReports extent =
	 * ExtentManager.getExtentReports();
	 * 
	 * // ExtentTest represents one test case in the Extent Report private
	 * ExtentTest test;
	 * 
	 * 
	 * // ========================================================= // TEST START //
	 * =========================================================
	 * 
	 * @Override public void onTestStart(ITestResult result) { // Get test
	 * description from @Test(description = "...") String testName =
	 * result.getMethod().getDescription();
	 * 
	 * System.out.println();
	 * System.out.println("==============================================");
	 * System.out.println("TEST STARTED : " + testName);
	 * System.out.println("==============================================");
	 * 
	 * // Create test in Extent Report test = extent.createTest(testName); // Add
	 * information to Extent Report test.info("Test Started"); }
	 * 
	 * 
	 * // ========================================================= // TEST PASS //
	 * =========================================================
	 * 
	 * @Override public void onTestSuccess(ITestResult result) {
	 * 
	 * // Get test description String testName =
	 * result.getMethod().getDescription();
	 * 
	 * System.out.println("TEST PASSED  : " + testName);
	 * 
	 * // Mark test as PASS in Extent Report test.pass("Test Passed"); }
	 * 
	 * 
	 * // ========================================================= // TEST FAILURE
	 * // =========================================================
	 * 
	 * @Override public void onTestFailure(ITestResult result) {
	 * 
	 * // Get test description String testName =
	 * result.getMethod().getDescription();
	 * 
	 * System.out.println("TEST FAILED  : " + testName);
	 * 
	 * System.out.println("FAILURE REASON:");
	 * 
	 * // Print complete exception/stack trace
	 * result.getThrowable().printStackTrace();
	 * 
	 * // Mark test as FAIL in Extent Report test.fail("Test Failed");
	 * 
	 * // Add exception details to Extent Report test.fail(result.getThrowable()); }
	 * 
	 * 
	 * // ========================================================= // TEST SKIPPED
	 * // =========================================================
	 * 
	 * @Override public void onTestSkipped(ITestResult result) {
	 * 
	 * // Get test description String testName =
	 * result.getMethod().getDescription();
	 * 
	 * System.out.println("TEST SKIPPED : " + testName);
	 * 
	 * // Mark test as SKIPPED in Extent Report test.skip("Test Skipped");
	 * 
	 * // Print reason if available if (result.getThrowable() != null) {
	 * result.getThrowable().printStackTrace(); } }
	 * 
	 * 
	 * // ========================================================= // TEST
	 * EXECUTION FINISHED //
	 * =========================================================
	 * 
	 * @Override public void onFinish(ITestContext context) { // Write all test
	 * information into the HTML report extent.flush(); }
	 */
}
