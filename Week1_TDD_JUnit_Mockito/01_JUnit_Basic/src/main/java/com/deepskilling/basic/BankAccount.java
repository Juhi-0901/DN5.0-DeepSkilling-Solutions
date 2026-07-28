package com.deepskilling.basic;

public class BankAccount {
    private double balance;
    public BankAccount(double initial) {
        if (initial < 0) throw new IllegalArgumentException("initial < 0");
        this.balance = initial;
    }
    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount <= 0");
        balance += amount;
    }
    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount <= 0");
        if (amount > balance) throw new IllegalStateException("insufficient funds");
        balance -= amount;
    }
    public double getBalance() { return balance; }
}
