package com.java.Assignment05_Inheritance;


//5. A university application has a parent class Person with a parameterized constructor that accepts name and age. A subclass Student has an additional attribute rollNumber. The subclass must initialize the parent attributes using super().

//Write a Java program demonstrating constructor execution in inheritance using super() and display all student details.


class Person {
	String name;
	int age;
	
	Person(String name,int age){
		this.name=name;
		this.age=age;
	}
}

class Student extends Person{
	int rollno;
	Student(String name,int age,int rollno){
		super(name,age);
		this.rollno=rollno;
		
	}
	
	void display(){
		System.out.println("Student Name :"+name);
		System.out.println("Student Age :"+age);
		System.out.println("Student Roll Number :"+rollno);
		
	}
}

public class Main {

	public static void main(String[] args) {
		Student s=new Student("Udhaya",21,70);
		s.display();
		

	}

}
