abstract class Vehicle {

    final String registrationNumber;
    double rentalRate;

    Vehicle(String reg, double rate) {
        registrationNumber = reg;
        rentalRate = rate;
    }

    abstract void calculateRentalCharge(int days);
}

class Car extends Vehicle {

    Car(String reg, double rate) {
        super(reg, rate);
    }

    void calculateRentalCharge(int days) {
        System.out.println("Car Rental: Rs. " + (rentalRate * days));
    }
}

class Bike extends Vehicle {

    Bike(String reg, double rate) {
        super(reg, rate);
    }

    void calculateRentalCharge(int days) {
        System.out.println("Bike Rental: Rs. " + (rentalRate * days));
    }
}

public class VehicleRental {

    public static void main(String[] args) {

        Car c = new Car("TN38AB1234", 1500);
        Bike b = new Bike("TN38CD5678", 500);

        c.calculateRentalCharge(3);
        b.calculateRentalCharge(3);
    }
}