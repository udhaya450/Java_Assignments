package com.java.Assignment05_Inheritance;

//2. A rental company has a parent class Vehicle with methods start() and stop(). The subclasses Car and Bike inherit these methods and have their own method called displayType().
// Implement inheritance and demonstrate how both subclasses reuse the parent class methods.

class Vehicle{
	void start() {
		System.out.println("Vehicle Starting Method");
	}
	void stop() {
		System.out.println("Vehicle Stopping Method");
	}
}

class Car extends Vehicle{
	@Override
	void start(){
		System.out.println("Car Started By Carkey");
	}
	void stop() {
		System.out.println("Car Finally Stoped By Handbrake");
	}
	void displaytype() {
		System.out.println("Car's Rent is 3000/per Day");
		
	}
}

class Bike extends Vehicle{
	@Override
	void start() {
		System.out.println("Bike Started By Self Button");
	}
	void stop() {
		System.out.println("Bike Finally Stoped By Neutral");
	}
	void displaytype() {
		System.out.println("Bike's Rent is 500/per Day ");
	}
}
public class RentalCompany {

	public static void main(String[] args) {
		Vehicle v=new Vehicle();
		Car c=new Car();
		Bike b=new Bike();
		v.start();
		
		System.out.println();
		c.start();
		c.stop();
		c.displaytype();
		
		System.out.println();
		b.start();
		b.stop();
		b.displaytype();
		
	}

}
