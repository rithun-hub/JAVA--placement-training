import java.util.Arrays;

public class QueueExpansion {

    // Event class
    static class Event {
        String name;

        Event(String name) {
            this.name = name;
        }

        public String toString() {
            return name;
        }
    }

    // Method to increase array capacity
    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                "New capacity cannot be smaller than current capacity"
            );
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        // Original event array
        Event[] current = {
            new Event("Event1"),
            new Event("Event2"),
            new Event("Event3")
        };

        // Display original array
        System.out.println("Original Queue:");
        System.out.println(Arrays.toString(current));

        // Increase capacity from 3 to 6
        Event[] expanded = growQueue(current, 6);

        // Display expanded array
        System.out.println("Expanded Queue:");
        System.out.println(Arrays.toString(expanded));
    }
}