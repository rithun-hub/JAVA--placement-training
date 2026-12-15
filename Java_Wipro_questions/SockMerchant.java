import java.util.Scanner;

public class SockMerchant {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of socks: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter " + n + " sock colours:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        boolean used[] = new boolean[n];

        int pairs = 0;

        for (int i = 0; i < n; i++) {

            if (used[i] == false) {

                for (int j = i + 1; j < n; j++) {

                    if (arr[i] == arr[j] && used[j] == false) {

                        pairs++;

                        used[i] = true;
                        used[j] = true;

                        break;
                    }
                }
            }
        }

        System.out.println("Total matching pairs: " + pairs);

        sc.close();
    }
}