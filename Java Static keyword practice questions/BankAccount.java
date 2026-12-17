public class BankAccount {

    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int accountNumber, double balance) {

        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");

        System.out.println("Annual Interest: " + calculateInterest(balance));
        System.out.println("-------------------------");
    }

    static double calculateInterest(double balance) {

        return balance * interestRate / 100;
    }

    static void changeInterestRate(double newRate) {

        interestRate = newRate;
    }

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(101, 10000);
        BankAccount b2 = new BankAccount(102, 20000);
        BankAccount b3 = new BankAccount(103, 30000);

        System.out.println("Before Interest Rate Revision");

        b1.display();
        b2.display();
        b3.display();

        BankAccount.changeInterestRate(8.0);

        System.out.println("\nAfter Interest Rate Revision");

        b1.display();
        b2.display();
        b3.display();

        System.out.println("Interest without object: "
                + BankAccount.calculateInterest(50000));
    }
}