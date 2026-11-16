package com.java.Assignment05_Inheritance;

// 4.An online shopping application has a parent class Product with attributes productId and price. Three subclasses, Electronics, Clothing, and Books, inherit from Product and display their respective product categories.

// Implement hierarchical inheritance and display the details of all three product types.

class Product {
	int productId;
	double price;
}

class Electronics extends Product{
	String name;
	void show() {
		System.out.println("Offer for Electronics is 10% :");
	}
}

class Clothes extends Product {
	String size;
	void show() {
		System.out.println("Offer for Clothes upto 20% :");
	}
}

class Books extends Product {
	String BookType;
	void show() {
		System.out.println("Offer for Books Upto 30%");
	}
}



public class OnlineShopping {

	public static void main(String[] args) {
		Electronics e=new Electronics();
		Clothes c=new Clothes();
		Books b=new Books();
		
		System.out.println("Electronics name :"+(e.name="Refrigerator"));
		e.show();
		System.out.println("Cloth Size :"+(c.size="XL"));
		c.show();
		System.out.println("Book Type :"+(b.BookType="Comics"));
		e.show();
		
		
		
		

	}

}
