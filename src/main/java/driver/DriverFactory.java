package driver;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.virtualauthenticator.HasVirtualAuthenticator;
import org.openqa.selenium.virtualauthenticator.VirtualAuthenticatorOptions;

import constants.Constants;

// It should only deal with creating the browser driver.
// Chrome     Firefox     Edge
public class DriverFactory {

	public static WebDriver createDriver(String browser) {
		WebDriver driver;
		boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

		switch (browser.toLowerCase()) {
		case Constants.CHROME:
			ChromeOptions chromeOptions = new ChromeOptions();
			chromeOptions.addArguments("--window-size=1920,1080");
			if (headless) {
				chromeOptions.addArguments("--headless=new");
			}
			// Stop Chrome's "save password" / password manager popups
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("credentials_enable_service", false);
			prefs.put("profile.password_manager_enabled", false);
			chromeOptions.setExperimentalOption("prefs", prefs);

			driver = new ChromeDriver(chromeOptions);
			break;
		case Constants.FIREFOX:
			driver = new FirefoxDriver();
			break;
		case Constants.EDGE:
			EdgeOptions edgeOptions = new EdgeOptions();
			if (headless) {
				edgeOptions.addArguments("--headless=new");
			}
			driver = new EdgeDriver(edgeOptions);
			break;
		default:
			throw new IllegalArgumentException("Unsupported browser: " + browser);
		}

		addVirtualAuthenticator(driver);
		return driver;
	}

	// Replaces Windows Hello with a fake authenticator, so the passkey popup never appears.
	// Only Chromium browsers (Chrome, Edge) support this; Firefox is skipped.
	private static void addVirtualAuthenticator(WebDriver driver) {
		if (driver instanceof HasVirtualAuthenticator) {
			VirtualAuthenticatorOptions authOptions = new VirtualAuthenticatorOptions()
					.setProtocol(VirtualAuthenticatorOptions.Protocol.CTAP2)
					.setTransport(VirtualAuthenticatorOptions.Transport.INTERNAL)
					.setHasResidentKey(true)
					.setHasUserVerification(true)
					.setIsUserVerified(true);

			((HasVirtualAuthenticator) driver).addVirtualAuthenticator(authOptions);
		}
	}
}