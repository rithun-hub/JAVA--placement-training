import java.util.Arrays;

public class GridIntegrity {

    // Method to compare two spreadsheet snapshots
    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    // Method to generate a hash value for the spreadsheet
    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        // First spreadsheet
        Object[][] sheet1 = {
            {"John", 100, 95.5, new Object[]{"A", "B"}},
            {"David", 200, 85.5, new Object[]{"C", "D"}}
        };

        // Second spreadsheet with identical contents
        Object[][] sheet2 = {
            {"John", 100, 95.5, new Object[]{"A", "B"}},
            {"David", 200, 85.5, new Object[]{"C", "D"}}
        };

        // Compare both spreadsheets
        boolean result = areSheetsEqual(sheet1, sheet2);

        // Generate hash values
        int digest1 = sheetDigest(sheet1);
        int digest2 = sheetDigest(sheet2);

        // Display results
        System.out.println("Sheets equal: " + result);

        System.out.println("Sheet 1 digest: " + digest1);

        System.out.println("Sheet 2 digest: " + digest2);

        System.out.println("Digests equal: " + (digest1 == digest2));
    }
}