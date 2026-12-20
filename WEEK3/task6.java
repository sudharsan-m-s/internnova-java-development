// Encapsulation
class BankAccount {

    private long accountNumber;
    private String accountHolderName;
    private double balance;

    // Setter Methods
    void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    // Getter Methods
    long getAccountNumber() {
        return accountNumber;
    }

    String getAccountHolderName() {
        return accountHolderName;
    }

    double getBalance() {
        return balance;
    }

    void displayDetails() {
        System.out.println("Account Number : " + getAccountNumber());
        System.out.println("Account Holder : " + getAccountHolderName());
        System.out.println("Balance        : " + getBalance());
    }
}

// Abstraction
abstract class Account {

    abstract void calculateInterest();

    void displayMessage() {
        System.out.println("Welcome to Banking System");
    }
}

// Child Class
class SavingsAccount extends Account {

    double balance;

    SavingsAccount(double balance) {
        this.balance = balance;
    }

    @Override
    void calculateInterest() {
        double interest = balance * 0.05;

        System.out.println("Interest Rate  : 5%");
        System.out.println("Interest Amount: " + interest);
    }
}

public class task6 {
    public static void main(String[] args) {

        // Encapsulation
        BankAccount b1 = new BankAccount();

        b1.setAccountNumber(10001);
        b1.setAccountHolderName("Sudharsan");
        b1.setBalance(25000);

        System.out.println("BANK ACCOUNT DETAILS");
        System.out.println("====================");

        b1.displayDetails();

        // Abstraction
        System.out.println("\nACCOUNT INTEREST DETAILS");
        System.out.println("========================");

        Account a1 = new SavingsAccount(25000);

        a1.displayMessage();
        a1.calculateInterest();
    }
}