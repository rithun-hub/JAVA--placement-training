public class Vehicle {

    // Instance variables
    String registrationNumber;
    String vehicleType;

    // Static variable
    static int totalVehicles = 0;

    // Constructor
    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;

        totalVehicles++;
    }

    // Display vehicle details
    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("----------------------");
    }

    // Static method to compare two vehicles
    static boolean sameCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();

        System.out.println("Total Vehicles: " + totalVehicles);

        System.out.println("Car and Bike same category? "
                + sameCategory(v1, v2));

        System.out.println("Car and Car same category? "
                + sameCategory(v1, v3));
    }
}