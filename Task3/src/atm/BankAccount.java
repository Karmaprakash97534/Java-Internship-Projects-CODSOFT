package atm;

import java.util.Scanner;


public class BankAccount {

    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    // Deposit money
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");

        } else if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful!");

        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Check account balance
    public double checkBalance() {
        return balance;
    }
}
