package com.java.Assignment06_ControlStatements;

import java.util.Scanner;

//  -- Q2. Electricity Bill Calculation
//
//  -- Calculate the electricity bill based on units consumed:
//
//  -- First 100 units: ₹2 per unit
//
//  -- Next 100 units: ₹3 per unit
//
//  -- Above 200 units: ₹5 per unit
//
//  -- Use if-else to calculate the total bill.


public class ElectricityBillCalculation {

	public static void main(String[] args) {
		
		double bill=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your Electricity units :");
		double units=sc.nextDouble();
		
		if(units<0) {
			System.out.println("Invalid Electricity Units");
		}
		else if(units<=100) {
			bill=(units*2.0);
		}
		else if(units<=200) {
			bill=(100*2.0)+((units-100)*3.0);
		}
		else if(units<=300) {
			bill=(100*2.0)+(100*3.0)+((units-200)*5.0);
		}
		else {
			System.out.println("If More than 300 Units the Electricity Bill is High ");
		}
		
		System.out.println("Your Eletricity units :"+units);
		System.out.println("Your total Electricity Bill :"+bill);
		
		sc.close();

	}

}
