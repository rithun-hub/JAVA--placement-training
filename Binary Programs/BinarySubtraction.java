import java.util.Scanner;

public class BinarySubtraction {

    public static String add(String a, String b) {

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

    public static String twosComplement(String b) {

        String ones = "";

        for (int i = 0; i < b.length(); i++) {

            if (b.charAt(i) == '0') {
                ones += "1";
            } else {
                ones += "0";
            }
        }

        String one = "0".repeat(b.length() - 1) + "1";

        return add(ones, one);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.next();

        System.out.print("Enter second binary number: ");
        String b = sc.next();

        int n = Math.max(a.length(), b.length());

        a = "0".repeat(n - a.length()) + a;
        b = "0".repeat(n - b.length()) + b;

        String complement = twosComplement(b);

        String result = add(a, complement);

        System.out.println("2's Complement: " + complement);
        System.out.println("Subtraction Result: " + result.substring(1));
    }
}