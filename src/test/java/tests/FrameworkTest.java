package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import driver.DriverManager;

public class FrameworkTest extends BaseTest {

	// This class is only for Testing purpose not a framework part

	@Test
	public void verifyFramework() {
		DriverManager.getDriver().get("https://www.amazon.in/");
		System.out.println("Current URL: " + DriverManager.getDriver().getCurrentUrl());
		System.out.println("Page Title: " + DriverManager.getDriver().getTitle());
	}
}
