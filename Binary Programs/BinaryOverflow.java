import java.util.Scanner;

public class BinaryOverflow {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.next();

        System.out.print("Enter second binary number: ");
        String b = sc.next();

        System.out.print("Enter fixed bit size: ");
        int n = sc.nextInt();

        a = "0".repeat(n - a.length()) + a;
        b = "0".repeat(n - b.length()) + b;

        String result = "";
        int carry = 0;

        for (int i = n - 1; i >= 0; i--) {

            int sum = (a.charAt(i) - '0')
                    + (b.charAt(i) - '0') + carry;

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        System.out.println("Addition Result: " + result);

        if (carry == 1) {
            System.out.println("Overflow Occurred!");
        } else {
            System.out.println("No Overflow");
        }
    }
}