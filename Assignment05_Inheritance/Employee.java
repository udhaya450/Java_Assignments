package com.java.Assignment05_Inheritance;

// 1.A company has a base class Employee with attributes name and salary. Two subclasses, Developer and Tester, inherit from Employee. Each subclass has an additional attribute: programmingLanguage for Developer and testingTool for Tester.
//  Write a Java program using inheritance to display the details of both employees.

class Employe{
	String name;
	double salary;
	int empid;
	
	void show() {
		System.out.println("Employee Details : ");
	}
}

class Developer extends Employe{
	String Progarmminglanguage;
	
	void display() {
		System.out.println("Developer Writes code ");
	}
}

class Tester extends Employe{
	String Testingtool;
	
	void display() {
		System.out.println("Tester Tests the Code");
	}
}
public class Employee {

	public static void main(String[] args) {
		
		Developer d=new Developer();
		
		d.show();
		System.out.println();
		System.out.println("developer Name :"+(d.name="Ram"));
		System.out.println("developer Id :"+(d.empid=14));
		System.out.println("Progarmming Language :"+(d.Progarmminglanguage="Java"));
		System.out.println("developer Salary :"+(d.salary=50000));
		d.display();
		
		System.out.println();
		
		Tester t=new Tester();
		System.out.println("Tester  Name :"+(t.name="laxman"));
		System.out.println("developer Id :"+(t.empid=15));
		System.out.println("Progarmming Language :"+(t.Testingtool="Selenium"));
		System.out.println("developer Salary :"+(t.salary=30000));
		d.display();
		
		
		
		
		
	}

}
