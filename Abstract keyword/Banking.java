abstract class BankAccount {

    final int accountNumber;
    double balance;

    static final double MIN_BALANCE = 1000;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int acc, double bal) {
        super(acc, bal);
    }

    void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance required");
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int acc, double bal) {
        super(acc, bal);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Current account withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class Banking {

    public static void main(String[] args) {

        SavingsAccount s = new SavingsAccount(101, 10000);
        CurrentAccount c = new CurrentAccount(102, 5000);

        s.deposit(2000);
        s.withdraw(3000);
        s.displayBalance();

        System.out.println();

        c.deposit(1000);
        c.withdraw(2000);
        c.displayBalance();
    }
}