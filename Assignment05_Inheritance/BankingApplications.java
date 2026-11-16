package com.java.Assignment05_Inheritance;

// 3. A banking application has three classes: BankAccount, SavingsAccount, and PremiumSavingsAccount. SavingsAccount inherits from BankAccount, while PremiumSavingsAccount inherits from SavingsAccount.

// Write a Java program to demonstrate multilevel inheritance and display account details at each level.

class BankAccount{
	String Holdername;
	void display() {
		System.out.println("Thanks To Choose Our Bank");
	}
	
}

class SavingsAccount extends BankAccount {
	int pin;
	double balance;
	void Accdetail() {
		System.out.println("This is SavingsAccount");
	}
}

class PremiumSavingsAccount extends SavingsAccount {
	void show() {
		System.out.println("This is Premium Savings Account .. Your Minimum balance $50,000");	}
		
	}

public class BankingApplications {

	public static void main(String[] args) {
		PremiumSavingsAccount p=new PremiumSavingsAccount();
		p.display();
		p.Accdetail();
		p.show();
		

	}

}
