import java.util.Scanner;

public class CountSetBits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== COUNT SET BITS =====");

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        int count = 0;

        // Check every number less than n
        for (int i = 1; i < n; i++) {

            int num = i;
            int setBits = 0;

            // Count the number of 1s in binary
            while (num > 0) {

                if (num % 2 == 1) {
                    setBits++;
                }

                num = num / 2;
            }

            // Check whether set bits equal k
            if (setBits == k) {
                count++;
            }
        }

        System.out.println("-------------------------");
        System.out.println("Total numbers: " + count);

        sc.close();
    }
}