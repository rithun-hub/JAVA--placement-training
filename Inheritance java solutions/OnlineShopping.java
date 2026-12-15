// Parent class
class Product {

    int id;
    String name;
    double price;

    // Constructor
    Product(int id, String name, double price) {

        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Returns original product price
    double finalPrice() {

        return price;
    }

    void display() {

        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Original Price: Rs." + price);
    }
}


// Child class of Product
class ElectronicProduct extends Product {

    int warrantyMonths;
    String brand;

    // Constructor
    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {

        super(id, name, price);

        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    // Add 18% GST
    double finalPrice() {

        double basePrice = super.finalPrice();

        double gst = basePrice * 18 / 100;

        return basePrice + gst;
    }

    void display() {

        super.display();

        System.out.println("Brand: " + brand);
        System.out.println("Warranty: " + warrantyMonths + " months");
    }
}


// Child class of ElectronicProduct
class Smartphone extends ElectronicProduct {

    int ram;
    int storage;
    int battery;

    double exchangeDiscount;

    // Constructor
    Smartphone(int id, String name, double price,
               int warrantyMonths, String brand,
               int ram, int storage, int battery,
               double exchangeDiscount) {

        super(id, name, price, warrantyMonths, brand);

        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    // Apply exchange discount
    double finalPrice() {

        double priceAfterGST = super.finalPrice();

        return priceAfterGST - exchangeDiscount;
    }

    void display() {

        super.display();

        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
        System.out.println("Exchange Discount: Rs." + exchangeDiscount);
    }
}


// Main class
public class OnlineShopping {

    public static void main(String[] args) {

        // Creating smartphone object
        Smartphone s1 = new Smartphone(
            101,
            "Samsung Galaxy S25",
            50000,
            24,
            "Samsung",
            8,
            256,
            5000,
            5000
        );

        System.out.println("===== SMARTPHONE DETAILS =====");

        s1.display();

        System.out.println("\n===== PRICE CALCULATION =====");

        System.out.println("Original Price: Rs." + s1.price);

        System.out.println("Price After GST: Rs."
                           + (s1.price * 1.18));

        System.out.println("Exchange Discount: Rs."
                           + s1.exchangeDiscount);

        System.out.println("Final Price: Rs."
                           + s1.finalPrice());
    }
}