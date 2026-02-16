package com.classobjectmethod;

public class Book {

	String title;
	String author;
	double price;
	
	Book(String title,String author,double price){
		this.title = title;
		this.author = author;
		this.price = price;
	}
	
	void discount(double dis) {
		price -= price * dis / 100;
		
	}
	
	void display() {
		System.out.println("Book Title: "+title+", Book Author: "+author+", Final Price: "+price);
		System.out.println();
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book book1 = new Book("Java","Narashimha",285.25);
		Book book2 = new Book("C++","MohanLaL",125.35);
		Book book3 = new Book("Data Structure","RajGopal",525.50);
		
		book1.discount(25);
		book2.discount(15);
		book3.discount(45);
		
		book1.display();
		book2.display();
		book3.display();
	}

}
