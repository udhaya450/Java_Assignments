
// 3.Scenario:

// A college stores student roll numbers and student names. The records must always be displayed in ascending order of roll numbers.

// Questions:

//     1.Which Map implementation will you use?

//     2.How are keys sorted?

//     3.Can duplicate keys be stored?


package com.java.Assignment28_Map;

import java.util.Map;
import java.util.TreeMap;

public class College {

	public static void main(String[] args) {
		
		TreeMap<Integer, String> students = new TreeMap<>();

        // Adding 5 student records
        students.put(105, "Arun");
        students.put(102, "Priya");
        students.put(104, "Rahul");
        students.put(101, "Divya");
        students.put(103, "Kumar");

        System.out.println("Student Records in Ascending Order:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

        // Adding duplicate roll number
        students.put(103, "Vijay");
        System.out.println("\nAfter Updating Roll Number 103:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

	}

}
