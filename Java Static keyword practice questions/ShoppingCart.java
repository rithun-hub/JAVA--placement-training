public class ShoppingCart {

    String customerName;

    int cartProducts = 0;

    static int totalProducts = 0;

    ShoppingCart(String customerName) {

        this.customerName = customerName;
    }

    void addProduct(int quantity) {

        cartProducts += quantity;

        totalProducts += quantity;

        System.out.println(quantity + " products added to " + customerName + "'s cart.");
    }

    void display() {

        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + cartProducts);
        System.out.println("-------------------------");
    }

    static void displayTotalProducts() {

        System.out.println("Total Products Added: " + totalProducts);
    }

    public static void main(String[] args) {

        ShoppingCart c1 = new ShoppingCart("Rithun");
        ShoppingCart c2 = new ShoppingCart("Arun");
        ShoppingCart c3 = new ShoppingCart("Karthi");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        System.out.println("\nIndividual Cart Details");

        c1.display();
        c2.display();
        c3.display();

        ShoppingCart.displayTotalProducts();
    }
}