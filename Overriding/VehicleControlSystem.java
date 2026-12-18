class Vehicle {

    String brand;
    String model;

    Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    protected void startEngine() {
        System.out.println("Starting Vehicle Engine");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle Service Completed");
    }
}

// Petrol Car
class PetrolCar extends Vehicle {

    PetrolCar(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void startEngine() {
        System.out.println("Petrol Engine Started using Ignition");
    }

    @Override
    public double calculateMileage() {
        return 18.5;
    }

    @Override
    public void displayVehicleDetails() {
        super.displayVehicleDetails();
        System.out.println("Fuel Type: Petrol");
    }
}

// Electric Car
class ElectricCar extends Vehicle {

    ElectricCar(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void startEngine() {
        System.out.println("Electric Motor Activated");
    }

    @Override
    public double calculateMileage() {
        return 7.5;
    }

    @Override
    public void displayVehicleDetails() {
        super.displayVehicleDetails();
        System.out.println("Fuel Type: Electric");
    }
}

// Hybrid Car
class HybridCar extends Vehicle {

    HybridCar(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void startEngine() {
        System.out.println("Petrol Engine and Electric Motor Activated");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        super.displayVehicleDetails();
        System.out.println("Fuel Type: Hybrid");
    }
}

public class VehicleControlSystem {

    public static void main(String[] args) {

        Vehicle v;

        v = new PetrolCar("Maruti", "Swift");
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre");
        v.displayVehicleDetails();
        v.serviceVehicle();

        System.out.println();

        v = new ElectricCar("Tata", "Nexon EV");
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/kWh");
        v.displayVehicleDetails();
        v.serviceVehicle();

        System.out.println();

        v = new HybridCar("Toyota", "Camry");
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre (equivalent)");
        v.displayVehicleDetails();
        v.serviceVehicle();
    }
}