package com.inheritance3;

public class CurrentAccount extends Account {

    private static final double OVERDRAFT_LIMIT = 5000;

    public CurrentAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= -OVERDRAFT_LIMIT) {
            balance -= amount;
            System.out.println("CurrentAccount: Withdrawn " + amount);
        } else {
            System.out.println("CurrentAccount: Overdraft limit exceeded");
        }
    }
}
