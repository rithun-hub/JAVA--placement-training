class BankAccount {

    int accountNumber;
    String holderName;
    double balance;

    // Default constructor
    BankAccount() {

        System.out.println("BankAccount created");
    }

    // Parameterized constructor
    BankAccount(int accountNumber, String holderName, double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Copy constructor
    BankAccount(BankAccount obj) {

        this.accountNumber = obj.accountNumber;
        this.holderName = obj.holderName;
        this.balance = obj.balance;
    }

    void display() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: Rs." + balance);
    }
}

class SavingsAccount extends BankAccount {

    double interestRate;
    double minimumBalance;

    // Default constructor
    SavingsAccount() {

        super();
    }

    // Parameterized constructor
    SavingsAccount(int accountNumber, String holderName,
                   double balance, double interestRate,
                   double minimumBalance) {

        super(accountNumber, holderName, balance);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Copy constructor
    SavingsAccount(BankAccount obj, double interestRate,
                   double minimumBalance) {

        super(obj);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Withdrawal method
    void withdraw(double amount) {

        if (balance - amount >= minimumBalance) {

            balance = balance - amount;

            System.out.println("Withdrawal successful!");
            System.out.println("Withdrawn Amount: Rs." + amount);
            System.out.println("Remaining Balance: Rs." + balance);

        } else {

            System.out.println("Withdrawal rejected!");
            System.out.println("Minimum balance must be maintained.");
        }
    }

    // Credit interest
    void creditInterest() {

        double interest = balance * interestRate / 100;

        balance = balance + interest;

        System.out.println("Interest Credited: Rs." + interest);
        System.out.println("Updated Balance: Rs." + balance);
    }

    // Display savings account details
    void display() {

        super.display();

        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: Rs." + minimumBalance);
    }
}

public class BankAccountUpgrade {

    public static void main(String[] args) {

        // Creating an existing bank account
        BankAccount b1 = new BankAccount(101, "Arun", 10000);

        System.out.println("--- Existing Bank Account ---");
        b1.display();

        // Creating a savings account as a copy
        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);

        System.out.println("\n--- Savings Account ---");
        s1.display();

        // Successful withdrawal
        System.out.println("\n--- First Withdrawal ---");
        s1.withdraw(3000);

        // Rejected withdrawal
        System.out.println("\n--- Second Withdrawal ---");
        s1.withdraw(6000);

        // Crediting interest
        System.out.println("\n--- Interest Credit ---");
        s1.creditInterest();

    }
}
