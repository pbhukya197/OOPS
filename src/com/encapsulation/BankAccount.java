package com.encapsulation;

public class BankAccount {

	private final String accountNumber; /* Read Only Variable */
	private double balance;  /* fully encapsulated */
	
//	Constructor
	public BankAccount(String accountNumber, double initialBalance) {
		this.accountNumber = accountNumber;
		if(initialBalance >= 0) {
			this.balance = initialBalance;
		}else {
			this.balance = 0;
			System.out.println("Initial Balance Cannot be Negative. Set to 0");
		}
	}
	
//	Read-Only Getter
	public String getAccountNumber() {
		return accountNumber;
	}
	
//	Deposit money
	public void deposit(double amount) {
		if(amount > 0) {
			balance += amount;
			System.out.println("Deposited: "+ amount);
		}else {
			System.out.println("Deposit amount must be positive...");
		}
	}
	
//	withdraw money
	public void withdraw(double amount) {
		if(amount > 0 && amount <= balance) {
			balance -= amount;
			System.out.println("Withdrawn: "+amount);
		}else {
			System.out.println("Insufficient balance or Invalid amounr...");
		}
	}

//	balance getter
	public double getBalance() {
		return balance;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount acc1 = new BankAccount("acc101", 5000);
		BankAccount acc2 = new BankAccount("acc201", 2500);
		
		acc1.deposit(2750);
		acc2.deposit(6575);
		
		acc1.withdraw(3500);
		acc2.withdraw(2500);
		
		System.out.println("AccountNumber : "+acc1.getAccountNumber());
		System.out.println("Final Balance : "+acc1.getBalance());
		System.out.println("AccountNumber : "+acc2.getAccountNumber());
		System.out.println("Final Balance : "+acc2.getBalance());
		
	}

}
