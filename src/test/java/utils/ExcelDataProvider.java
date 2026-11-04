
package utils;

import org.testng.annotations.DataProvider;

public class ExcelDataProvider {

	@DataProvider(name = "validEmailData")
	public static Object[][] getValidEmailData() {

		try {
			// Read TC-05 data directly from Excel
			Object[][] data = ExcelUtility.getTestDataByTCID("TC-05");

			return data;

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to read test data from Excel", e);
		}
	}

	@DataProvider(name = "validMobileData")
	public static Object[][] getValidMobileData() {

		try {
			// Read TC-06 data directly from Excel
			Object[][] data = ExcelUtility.getTestDataByTCID("TC-06");

			// Extract mobile number from Column D (index 3)
			String mobile = (String) data[0][3];

			// Return only the mobile number to the test method
			return new Object[][] { { mobile } };

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to read TC-06 test data", e);
		}
	}
}