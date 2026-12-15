import java.util.Arrays;

public class InsertionPoint {

    public static int findOrInsertionSlot(
            long[] timestamps,
            int fromIndex,
            int toIndex,
            long targetKey) {

        // Search within the specified range
        int result = Arrays.binarySearch(
            timestamps, fromIndex, toIndex, targetKey
        );

        // If the element is not found
        if (result < 0) {
            return -result - 1;
        }

        // If the element is found
        return result;
    }

    public static void main(String[] args) {

        long[] timestamps = {10, 20, 30, 40, 50, 60};

        int fromIndex = 1;
        int toIndex = 5;

        long targetKey = 35;

        int position = findOrInsertionSlot(
            timestamps, fromIndex, toIndex, targetKey
        );

        System.out.println("Insertion position: " + position);
    }
}