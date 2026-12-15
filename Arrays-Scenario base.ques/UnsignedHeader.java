import java.util.Arrays;

public class UnsignedHeader {

    // Method to compare two byte arrays as unsigned values
    public static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] value200 = {(byte) 200};
        byte[] value50 = {(byte) 50};
        byte[] value127 = {(byte) 127};

        // Compare 200 with 50
        int result1 = compareUnsignedHeaders(value200, value50);

        // Compare 200 with 127
        int result2 = compareUnsignedHeaders(value200, value127);

        System.out.println("200 compared with 50: " + result1);
        System.out.println("200 compared with 127: " + result2);

        // Assertions to verify the results
        assert result1 > 0 : "200 should be greater than 50";
        assert result2 > 0 : "200 should be greater than 127";

        System.out.println("All assertions passed!");
    }
}