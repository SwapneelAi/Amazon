package report;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

// Create and manage the ExtentReports object.
public class ExtentManager {

	// Give me the ExtentReports object.
	public static ExtentReports extent;

	public static synchronized ExtentReports getExtentReports() {
		if (extent == null) {
			// extent → null
			String timestamp = new SimpleDateFormat("yy-MM-dd_HH_mm_ss").format(new Date());
			String folderPath = "test-output/ExtentReport_" + timestamp;
			String reportPath = folderPath + "/ExtentReport.html";

			// Initialize Spark Reporter: Create an HTML reporter and tell it where the HTML
			// file should be created.
			ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

			// Create ExtentReports and attach reporter
			// extent → ExtentReports object
			extent = new ExtentReports(); // Object created: ExtentReports object
			extent.attachReporter(sparkReporter); // Without attaching the reporter, ExtentReports doesn't know
													// where/how to generate this HTML report.

			// Configure report appearance: This sets the HTML document title.
			sparkReporter.config().setReportName("Automation Test Report");
			sparkReporter.config().setDocumentTitle("Execution Report");

			// Add environment information: Add tester information
			extent.setSystemInfo("Tester", "Swapneel");
			extent.setSystemInfo("OS", System.getProperty("os.name"));
			extent.setSystemInfo("Browser", "Chrome");
		}
		return extent;
	}

}
