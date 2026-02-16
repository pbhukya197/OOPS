package com.inheritance3;

public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 1000;

    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("SavingsAccount: Withdrawn " + amount);
        } else {
            System.out.println("SavingsAccount: Minimum balance must be maintained");
        }
    }
}
