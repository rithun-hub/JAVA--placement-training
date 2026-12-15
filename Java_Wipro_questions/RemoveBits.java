import java.util.Scanner;

public class RemoveBits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get the number of elements
        System.out.print("Enter array size: ");
        int N = sc.nextInt();

        // Create array
        int V[] = new int[N];

        // Get array elements
        System.out.println("Enter " + N + " numbers:");

        for (int i = 0; i < N; i++) {
            V[i] = sc.nextInt();
        }

        // Get number of bits to remove
        System.out.print("Enter number of spikes: ");
        int n = sc.nextInt();

        // Remove last n binary digits
        System.out.println("Final array:");

        for (int i = 0; i < N; i++) {
            V[i] = V[i] >> n;
            System.out.print(V[i] + " ");
        }

        sc.close();
    }
}