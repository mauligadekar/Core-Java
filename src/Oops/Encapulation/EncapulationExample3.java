package Oops.Encapulation;

class BankAccount1 {
    // Declare the balance field as private (Data Hiding)
    private double balance;

    // Getter method to retrieve the current balance
    public double getBalance() {
        return balance;
    }

    // Setter method with validation logic
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
            System.out.println("Success: Balance updated to $" + balance);
        } else {
            System.out.println("Error: Balance cannot be negative. Value not updated.");
        }
    }
}

public class EncapulationExample3 {
    public static void main(String[] args) {

        // Create an instance of BankAccount
        BankAccount1 account = new BankAccount1();

        // 1. Attempt to assign a valid balance
        System.out.println("Setting balance to 500.0...");
        account.setBalance(500.0);
        System.out.println("Current Balance: $" + account.getBalance());

        System.out.println("-----------------------------------");

        // 2. Attempt to assign an invalid (negative) balance
        System.out.println("Setting balance to -150.0...");
        account.setBalance(-150.0);
        System.out.println("Current Balance: $" + account.getBalance());
    }
}
/*
Validation in Setter (setBalance): Before updating the field,
an if (balance >= 0) condition checks whether the input meets business requirements.

If valid, this.balance = balance; executes and saves the new amount.
If invalid, the method rejects the assignment and prints an error message, preserving the previous balance.

Controlled Read Access (getBalance): The getBalance() method allows other classes to access
the current balance without risking unintended modifications.

Preserving Data Integrity: When the second call attempts to pass -150.0, the setter filters it out,
keeping the balance secure at $500.0.
 */