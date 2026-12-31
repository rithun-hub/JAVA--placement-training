import java.util.Scanner;

public class ConsecutiveOnes {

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

    public static int countConsecutiveOnes(String binary) {

        int count = 0;
        int max = 0;

        for (int i = 0; i < binary.length(); i++) {

            if (binary.charAt(i) == '1') {

                count++;

                if (count > max) {
                    max = count;
                }

            } else {

                count = 0;
            }
        }

        return max;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        String binary = decimalToBinary(n);

        int result = countConsecutiveOnes(binary);

        System.out.println("Binary Number: " + binary);

        System.out.println("Maximum Consecutive 1s: " + result);
    }
}