import java.util.Scanner;

public class HexEvenOdd {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hexadecimal number: ");
        String hex = sc.next().toUpperCase();

        char last = hex.charAt(hex.length() - 1);

        if (last == '0' || last == '2' ||
            last == '4' || last == '6' ||
            last == '8' || last == 'A' ||
            last == 'C' || last == 'E') {

            System.out.println("Even Number");

        } else {

            System.out.println("Odd Number");
        }
    }
}