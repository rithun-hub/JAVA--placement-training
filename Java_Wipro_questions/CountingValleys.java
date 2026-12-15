import java.util.Scanner;

public class CountingValleys {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of steps: ");
        int n = sc.nextInt();

        System.out.print("Enter the path: ");
        String path = sc.next();

        int altitude = 0;
        int valleys = 0;

        for (int i = 0; i < n; i++) {

            if (path.charAt(i) == 'U') {
                altitude++;

                if (altitude == 0) {
                    valleys++;
                }
            } 
            else if (path.charAt(i) == 'D') {
                altitude--;
            }
        }

        System.out.println("Number of valleys: " + valleys);

        sc.close();
    }
}