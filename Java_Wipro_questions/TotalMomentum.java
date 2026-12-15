import java.util.Scanner;

public class TotalMomentum {

    static class Node {
        int mass, velocity;
        Node next;

        Node(int m, int v) {
            mass = m;
            velocity = v;
            next = null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        System.out.println("Enter mass and velocity:");

        for (int i = 0; i < n; i++) {

            int m = sc.nextInt();
            int v = sc.nextInt();

            Node newNode = new Node(m, v);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        int total = 0;
        Node current = head;

        while (current != null) {
            total = total + (current.mass * current.velocity);
            current = current.next;
        }

        System.out.println("Total Momentum: " + total);

        sc.close();
    }
}