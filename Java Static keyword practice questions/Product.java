public class Product {

    // Instance variables
    int productId;
    String productName;
    double price;

    // Static variable
    static double taxPercentage = 18.0;

    // Constructor
    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // Static method to calculate final price
    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    // Static method to change tax percentage
    static void changeTax(double newTax) {
        taxPercentage = newTax;
    }

    // Display product details
    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Original Price: " + price);
        System.out.println("Tax: " + taxPercentage + "%");
        System.out.println("Final Price: " + calculateFinalPrice(price));
        System.out.println("------------------------");
    }

    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 5000);

        System.out.println("Before Tax Change (18%)");

        p1.display();
        p2.display();
        p3.display();

        // Change common tax percentage
        changeTax(12.0);

        System.out.println("\nAfter Tax Change (12%)");

        p1.display();
        p2.display();
        p3.display();

        // Calculate without creating an object
        System.out.println("Final price of Rs.10000: "
                + calculateFinalPrice(10000));
    }
}