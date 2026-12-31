import java.util.Scanner;

public class BinaryToDecimal {

    public static long convert(String binary) {

        long decimal = 0;

        for (int i = 0; i < binary.length(); i++) {

            int bit = binary.charAt(i) - '0';

            decimal = decimal * 2 + bit;
        }

        return decimal;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        String binary = sc.next();

        long decimal = convert(binary);

        System.out.println("Decimal Number: " + decimal);
    }
}