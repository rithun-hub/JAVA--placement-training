import java.util.Scanner;

public class BinaryOddEven {

    public static String decimalToBinary(int n) {

        String binary = "";

        if (n == 0) {
            return "0";
        }

        while (n > 0) {

            binary = (n % 2) + binary;
            n = n / 2;
        }

        return binary;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        String binary = decimalToBinary(n);

        int count = 0;

        for (int i = 0; i < binary.length(); i++) {

            if (binary.charAt(i) == '1') {
                count++;
            }
        }

        System.out.println("Binary Number: " + binary);
        System.out.println("Number of 1s: " + count);

        if (count % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
}