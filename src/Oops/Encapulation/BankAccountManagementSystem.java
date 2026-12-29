package Oops.Encapulation;

class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;

        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
        }
    }

    // Getter method for account number
    public String getAccountNumber() {
        return accountNumber;
    }
    // Getter method for account holder name
    public String getAccountHolderName() {
        return accountHolderName;
    }
    // Getter method for balance
    public double getBalance() {
        return balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    // Withdraw money
    public void withdraw(double amount) {
        if (amount <= 0) { System.out.println("Invalid withdrawal amount."); } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance = balance - amount;
            System.out.println("Amount withdrawn: ₹" + amount);
        }
    }
}

public class BankAccountManagementSystem {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("ACC1001", "Rahul", 10000);

        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolderName());
        System.out.println("Initial Balance: ₹" + account.getBalance());

        account.deposit(5000);
        System.out.println("Balance after deposit: ₹" + account.getBalance());

        account.withdraw(3000);
        System.out.println("Balance after withdrawal: ₹" + account.getBalance());

        account.withdraw(20000);
        System.out.println("Final Balance: ₹" + account.getBalance());
    }
}
