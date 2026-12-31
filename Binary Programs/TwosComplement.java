import java.util.Scanner;

public class TwosComplement {

    public static String addBinary(String a, String b) {

        String result = "";
        int carry = 0;

        for (int i = a.length() - 1; i >= 0; i--) {

            int sum = (a.charAt(i) - '0')
                    + (b.charAt(i) - '0') + carry;

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        return result;
    }

    public static String findTwosComplement(String binary) {

        String ones = "";

        for (int i = 0; i < binary.length(); i++) {

            if (binary.charAt(i) == '0') {
                ones += "1";
            } else {
                ones += "0";
            }
        }

        String one = "0".repeat(binary.length() - 1) + "1";

        return addBinary(ones, one);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        String binary = sc.next();

        String complement = findTwosComplement(binary);

        System.out.println("Original Number: " + binary);

        System.out.println("2's Complement: " + complement);

        String verification = addBinary(binary, complement);

        System.out.println("Verification Result: " + verification);

        if (verification.equals("0".repeat(binary.length()))) {
            System.out.println("Verification Successful!");
        }
    }
}