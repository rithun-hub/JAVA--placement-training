class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) {
        return balance;
    }
}

// Savings Account
class SavingsAccount extends BankAccount {

    SavingsAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Rejected: Minimum balance of ₹5000 required");
        }
        return balance;
    }
}

// Current Account
class CurrentAccount extends BankAccount {

    CurrentAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 50000) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Rejected: Overdraft limit exceeded");
        }
        return balance;
    }
}

// Senior Citizen Account
class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Rejected: Withdrawal limit exceeded");
        }
        return balance;
    }
}

public class BankApplication{
    public static void main(String[] args) {

        BankAccount account;

        account = new SavingsAccount(101, 20000);
        System.out.println("Savings Balance: ₹"
                + account.withdraw(10000));

        System.out.println();

        account = new CurrentAccount(102, 30000);
        System.out.println("Current Balance: ₹"
                + account.withdraw(70000));

        System.out.println();

        account = new SeniorCitizenAccount(103, 15000);
        System.out.println("Senior Citizen Balance: ₹"
                + account.withdraw(16000));
    }
}