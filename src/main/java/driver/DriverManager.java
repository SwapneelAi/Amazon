package driver;

import org.openqa.selenium.WebDriver;

public class DriverManager {

	public static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static void setDriver(WebDriver driverInstance) {
		driver.set(driverInstance);
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

//	public static void quitDriver() {
//		WebDriver driverIndtance = driver.get();		// for parallell execution: driver.get() retrieves the WebDriver assigned to the current thread.
//		if(driverIndtance != null) {
//			driver.get().quit();
//			driver.remove();
//		}
//	}

	public static void quitDriver() {
		// Get the WebDriver assigned to the current thread
		WebDriver driverInstance = driver.get();
		if (driverInstance != null) {
			try {
				driverInstance.quit();
			} finally {
				// Remove the WebDriver reference for this thread
				driver.remove();
			}
		}
	}
}