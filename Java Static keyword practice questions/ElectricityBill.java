public class ElectricityBill {

    int consumerNumber;
    double units;

    static double pricePerUnit = 5.50;

    ElectricityBill(int consumerNumber, double units) {

        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    void displayBill() {

        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Price Per Unit: Rs." + pricePerUnit);
        System.out.println("Bill Amount: Rs." + calculateBill(units));
        System.out.println("-------------------------");
    }

    static double calculateBill(double units) {

        return units * pricePerUnit;
    }

    static void changeRate(double newRate) {

        pricePerUnit = newRate;
    }

    public static void main(String[] args) {

        ElectricityBill e1 = new ElectricityBill(101, 100);
        ElectricityBill e2 = new ElectricityBill(102, 200);
        ElectricityBill e3 = new ElectricityBill(103, 300);

        System.out.println("Before Rate Revision");

        e1.displayBill();
        e2.displayBill();
        e3.displayBill();

        ElectricityBill.changeRate(7.00);

        System.out.println("\nAfter Rate Revision");

        e1.displayBill();
        e2.displayBill();
        e3.displayBill();

        System.out.println("Bill without object: Rs."
                + ElectricityBill.calculateBill(500));
    }
}