import java.util.Scanner;

public class BreakingRecords {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of visits: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter the ranks:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int minRank = arr[0];

        int count = 0;

        for (int i = 1; i < n; i++) {

            if (arr[i] < minRank) {

                minRank = arr[i];

                count++;
            }
        }

        System.out.println("Number of records cut: " + count);

        sc.close();
    }
}