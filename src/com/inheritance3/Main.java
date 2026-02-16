package com.inheritance3;

public class Main {
    public static void main(String[] args) {

        Account savings = new SavingsAccount(5000);
        Account current = new CurrentAccount(2000);

        savings.withdraw(3500);   // ❌ blocked
        savings.withdraw(3000);   // ✅ allowed

        current.withdraw(6000);   // ❌ blocked
        current.withdraw(5000);   // ✅ allowed

        System.out.println("Savings Balance: " + savings.getBalance());
        System.out.println("Current Balance: " + current.getBalance());
    }
}
