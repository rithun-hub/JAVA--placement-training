import java.util.Arrays;
import java.util.List;

public class ShiftRoster {

    // Method to reset all worker roles
    public static void resetShiftRoster(String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);

    }

    public static void main(String[] args) {

        // Original worker roles
        String[] roster = {
            "Manager",
            "Developer",
            "Tester"
        };

        System.out.println("Original Roster:");
        System.out.println(Arrays.toString(roster));

        // Reset all roles
        resetShiftRoster(roster, "Available");

        System.out.println("\nUpdated Roster:");
        System.out.println(Arrays.toString(roster));

        // Convert array into a fixed-size list
        List<String> workerList = Arrays.asList(roster);

        // Change an element using list.set()
        workerList.set(0, "Team Leader");

        System.out.println("\nAfter list.set():");
        System.out.println("List: " + workerList);
        System.out.println("Array: " + Arrays.toString(roster));

        // Try adding a new element
        try {

            workerList.add("New Worker");

        } catch (UnsupportedOperationException e) {

            System.out.println("\nCannot add new elements to this list.");

        }
    }
}