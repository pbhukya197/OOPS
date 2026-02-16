package com.encapsulation;

public class Product {

    private String name;
    private double price;
    private int stock;

    // constructor
    public Product(String name, double price, int stock) {
        this.name = name;
        setPrice(price);   // validation applied
        setStock(stock);   // validation applied
    }

    // name getter & setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // price getter & setter (no negative allowed)
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative.");
        }
    }

    // stock getter & setter (no negative allowed)
    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Stock cannot be negative.");
        }
    }

    // display product details
    public void display() {
        System.out.println("Product Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Stock: " + stock);
    }

    public static void main(String[] args) {

        Product p = new Product("Laptop", 55000, 10);

        p.setPrice(-200);   // ❌ blocked
        p.setStock(15);     // ✅ allowed

        p.display();
    }
}
