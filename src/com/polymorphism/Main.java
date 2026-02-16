package com.polymorphism;

public class Main {
    public static void main(String[] args) {

        Payment payment;

        payment = new CardPayment();
        payment.pay(1500);

        payment = new UPIPayment();
        payment.pay(800);

        payment = new CashPayment();
        payment.pay(500);
    }
}
