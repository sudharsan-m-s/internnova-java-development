class BankAccount {
    String accountHolderName;
    long accountNumber;
    double balance;

    static int totalAccounts = 0;

    BankAccount(String accountHolderName, long accountNumber, double balance) {

        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;

        totalAccounts++;
    }

    void displayDetails() {
        System.out.println("Account Holder : " + accountHolderName);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Balance        : " + balance);
        System.out.println("---------------------------");
    }
}

public class task3 {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount("Sudharsan", 10001, 15000);
        BankAccount b2 = new BankAccount("Arun", 10002, 20000);
        BankAccount b3 = new BankAccount("Kumar", 10003, 25000);

        System.out.println("BANK ACCOUNT DETAILS");

        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();

        System.out.println("Total Bank Accounts: " + BankAccount.totalAccounts);
    }
}