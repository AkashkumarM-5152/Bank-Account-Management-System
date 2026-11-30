
class BankAccount {
    int accountNumber;
    String accountHolderName;
    double balance;

    // Parameterized constructor
    BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Deposit method
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println(amount + " deposited successfully.");
    }

    // Withdrawal method
    void withdraw(double amount) {
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println(amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    // Check balance method
    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    // Display account details method
    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {

        // Creating two BankAccount objects
        BankAccount account1 = new BankAccount(101, "Rahul", 5000);
        BankAccount account2 = new BankAccount(102, "Priya", 10000);

        // Operations on Account 1
        System.out.println("----- Account 1 -----");
        account1.deposit(2000);
        account1.withdraw(1000);
        account1.checkBalance();
        account1.displayDetails();

        // Operations on Account 2
        System.out.println("\n----- Account 2 -----");
        account2.deposit(3000);
        account2.withdraw(1500);
        account2.checkBalance();
        account2.displayDetails();
    }
}
