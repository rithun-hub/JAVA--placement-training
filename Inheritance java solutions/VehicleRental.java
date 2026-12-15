class Vehicle {

    String registrationNumber;
    String brand;
    double rentPerDay;

    // Default constructor
    Vehicle() {

        System.out.println("Vehicle default constructor called");
    }

    // Parameterized constructor
    Vehicle(String registrationNumber, String brand, double rentPerDay) {

        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;

        System.out.println("Vehicle parameterized constructor called");
    }

    // Copy constructor
    Vehicle(Vehicle obj) {

        this.registrationNumber = obj.registrationNumber;
        this.brand = obj.brand;
        this.rentPerDay = obj.rentPerDay;

        System.out.println("Vehicle copy constructor called");
    }

    void display() {

        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: Rs." + rentPerDay);
    }
}

class Car extends Vehicle {

    int seats;
    boolean hasAC;

    // Default constructor
    Car() {

        super();

        System.out.println("Car default constructor called");
    }

    // Parameterized constructor
    Car(String registrationNumber, String brand,
        double rentPerDay, int seats, boolean hasAC) {

        super(registrationNumber, brand, rentPerDay);

        this.seats = seats;
        this.hasAC = hasAC;

        System.out.println("Car parameterized constructor called");
    }

    // Copy constructor
    Car(Car obj) {

        super(obj);

        this.seats = obj.seats;
        this.hasAC = obj.hasAC;

        System.out.println("Car copy constructor called");
    }

    // Calculate rent
    double calculateRent(int days) {

        double totalRent = rentPerDay * days;

        if (hasAC) {

            totalRent = totalRent + (totalRent * 10 / 100);
        }

        return totalRent;
    }

    // Display details
    void display() {

        super.display();

        System.out.println("Seats: " + seats);
        System.out.println("AC Available: " + hasAC);
    }
}

public class VehicleRental {

    public static void main(String[] args) {

        // 1. Fully specified car
        System.out.println("\n--- Creating Full Car ---");

        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);

        c1.display();

        System.out.println("Rent for 5 days: Rs." + c1.calculateRent(5));


        // 2. Placeholder car
        System.out.println("\n--- Creating Placeholder Car ---");

        Car c2 = new Car();

        c2.display();


        // 3. Copy of existing car
        System.out.println("\n--- Creating Copy Car ---");

        Car c3 = new Car(c1);

        c3.display();

        System.out.println("Rent for 3 days: Rs." + c3.calculateRent(3));

    }
}
