abstract class Payment {

    final int transactionId;
    double amount;

    Payment(int id, double amount) {
        transactionId = id;
        this.amount = amount;
    }

    void validateTransaction() {
        if (amount > 0) {
            System.out.println("Transaction Validated");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    abstract void processPayment();
}

class CreditCard extends Payment {

    CreditCard(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Credit Card Payment Successful");
    }
}

class UPI extends Payment {

    UPI(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("UPI Payment Successful");
    }
}

class NetBanking extends Payment {

    NetBanking(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Net Banking Payment Successful");
    }
}

public class PaymentGateway {

    public static void main(String[] args) {

        CreditCard c = new CreditCard(101, 5000);
        UPI u = new UPI(102, 2000);
        NetBanking n = new NetBanking(103, 3000);

        c.validateTransaction();
        c.processPayment();

        System.out.println();

        u.validateTransaction();
        u.processPayment();

        System.out.println();

        n.validateTransaction();
        n.processPayment();
    }
}