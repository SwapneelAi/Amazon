package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	// Excel file path
	private static final String FILE_PATH = "src/test/resources/testdata/Amazon_Automation_TestData.xlsx";

	// Excel sheet name
	private static final String SHEET_NAME = "LoginTestData";

	// =========================================================
	// GET TEST DATA BY TC ID
	// =========================================================

	public static Object[][] getTestDataByTCID(String tcId) throws IOException {

		DataFormatter formatter = new DataFormatter();

		// Open workbook locally for this call.
		// try-with-resources closes the workbook and file automatically.
		try (FileInputStream fileInputStream = new FileInputStream(FILE_PATH);
				Workbook workbook = WorkbookFactory.create(fileInputStream)) {

			Sheet sheet = workbook.getSheet(SHEET_NAME);

			if (sheet == null) {
				throw new IllegalStateException("Excel sheet not found: " + SHEET_NAME);
			}

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				if (row == null) {
					continue;
				}

				// Read TC_ID from Column A
				String excelTCID = formatter.formatCellValue(row.getCell(0));

				// Compare requested TC_ID with Excel TC_ID
				if (excelTCID.equalsIgnoreCase(tcId)) {
					Object[][] data = new Object[1][6];
					// Column A: TC_ID
					data[0][0] = formatter.formatCellValue(row.getCell(0));
					// Column B: Test Scenario
					data[0][1] = formatter.formatCellValue(row.getCell(1));
					// Column C: Email
					data[0][2] = formatter.formatCellValue(row.getCell(2));
					// Column D: Mobile
					data[0][3] = formatter.formatCellValue(row.getCell(3));
					// Column E: Test Data
					data[0][4] = formatter.formatCellValue(row.getCell(4));
					// Column F: Expected Result
					data[0][5] = formatter.formatCellValue(row.getCell(5));

					return data;
				}
			}
		}

		// TC ID not found
		return new Object[0][0];
	}

	/*
	 * public static Workbook workbook;
	 * 
	 * // Excel sheet private static Sheet sheet;
	 * 
	 * // Excel file path private static final String FILE_PATH =
	 * "src/test/resources/testdata/Amazon_Automation_TestData.xlsx";
	 * 
	 * // Excel sheet name private static final String SHEET_NAME = "LoginTestData";
	 * 
	 * // ========================================================= // OPEN WORKBOOK
	 * // =========================================================
	 * 
	 * public static void openWorkbook() throws IOException {
	 * 
	 * FileInputStream fileInputStream = new FileInputStream(FILE_PATH);
	 * 
	 * // Load Excel workbook into memory workbook =
	 * WorkbookFactory.create(fileInputStream);
	 * 
	 * // Select Excel sheet sheet = workbook.getSheet(SHEET_NAME); }
	 * 
	 * // ========================================================= // GET TEST DATA
	 * BY TC ID // =========================================================
	 * 
	 * public static Object[][] getTestDataByTCID(String tcId) {
	 * 
	 * DataFormatter formatter = new DataFormatter();
	 * 
	 * 
	 * // Excel structure: // // Column 0 = TC_ID Column 1 = Test_Scenario Column 2
	 * = Email Column 3 = Mobile // Column 4 = Test_Data Column 5 = Expected_Result
	 * //
	 * 
	 * for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	 * 
	 * Row row = sheet.getRow(i);
	 * 
	 * if (row == null) { continue; }
	 * 
	 * // Read TC_ID from Column A String excelTCID =
	 * formatter.formatCellValue(row.getCell(0));
	 * 
	 * // Compare Excel TC_ID with requested TC_ID if
	 * (excelTCID.equalsIgnoreCase(tcId)) {
	 * 
	 * Object[][] data = new Object[1][6];
	 * 
	 * // TC_ID data[0][0] = formatter.formatCellValue(row.getCell(0)); // Test
	 * Scenario data[0][1] = formatter.formatCellValue(row.getCell(1)); // Email
	 * data[0][2] = formatter.formatCellValue(row.getCell(2)); // Mobile data[0][3]
	 * = formatter.formatCellValue(row.getCell(3)); // Test Data data[0][4] =
	 * formatter.formatCellValue(row.getCell(4)); // Expected Result data[0][5] =
	 * formatter.formatCellValue(row.getCell(5)); return data; } } // TC ID not
	 * found return new Object[0][0]; }
	 * 
	 * // ========================================================= // CLOSE
	 * WORKBOOK // =========================================================
	 * 
	 * public static void closeWorkbook() throws IOException { if (workbook != null)
	 * { workbook.close(); workbook = null; } }
	 */

	/*
	 * Previous implementation Shared static Workbook Shared static Sheet Separate
	 * openWorkbook() call Separate closeWorkbook() call Possible shared-state
	 * interference
	 * 
	 * New implementation Local workbook for each call Local sheet for each call
	 * Workbook opens inside getTestDataByTCID() Try-with-resources closes resources
	 * automatically Each call reads its own workbook instance
	 */
}
