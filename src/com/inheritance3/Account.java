package com.inheritance3;

public class Account {

    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) {
        System.out.println("Withdraw method in Account");
    }

    public double getBalance() {
        return balance;
    }
}
