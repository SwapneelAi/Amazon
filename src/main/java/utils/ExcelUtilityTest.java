
package utils;

public class ExcelUtilityTest {

    public static void main(String[] args) {

        try {

            // Step 1: Read TC-05 data
            Object[][] tc05Data =
                    ExcelUtility.getTestDataByTCID("TC-05");

            // Step 2: Print TC-05 data
            System.out.println("========== TC-05 ==========");
            System.out.println("TC ID        : " + tc05Data[0][0]);
            System.out.println("Test Scenario: " + tc05Data[0][1]);
            System.out.println("Email        : " + tc05Data[0][2]);
            System.out.println("Mobile       : " + tc05Data[0][3]);
            System.out.println("Test Data    : " + tc05Data[0][4]);
            System.out.println("Expected     : " + tc05Data[0][5]);

            // Step 3: Read TC-06 data
            Object[][] tc06Data =
                    ExcelUtility.getTestDataByTCID("TC-06");

            // Step 4: Print TC-06 data
            System.out.println();
            System.out.println("========== TC-06 ==========");
            System.out.println("TC ID        : " + tc06Data[0][0]);
            System.out.println("Test Scenario: " + tc06Data[0][1]);
            System.out.println("Email        : " + tc06Data[0][2]);
            System.out.println("Mobile       : " + tc06Data[0][3]);
            System.out.println("Test Data    : " + tc06Data[0][4]);
            System.out.println("Expected     : " + tc06Data[0][5]);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}