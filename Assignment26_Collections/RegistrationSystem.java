package com.java.Assignment26_Collections;

import java.util.HashSet;

//4. A registration system should not allow duplicate email addresses.
//Question: Which collection should be used?

public class RegistrationSystem {

	public static void main(String[] args) {
		
		HashSet<String> emails = new HashSet<>();
		
		 // Adding 5 email records
        emails.add("vijay@gmail.com");
        emails.add("ragavan@gmail.com");
        emails.add("Selvan@gmail.com");
        emails.add("Mugilan@gmail.com");
        emails.add("Mani@gmail.com");

        System.out.println("Registered Emails: " + emails);

        // Adding duplicate email
        boolean result = emails.add("arun@gmail.com");

        if (result) {
            System.out.println("Email registered successfully");
        }
        else {
            System.out.println("Email already exists!");
        }

        // Checking email availability
        if (emails.contains("priya@gmail.com")) {
            System.out.println("Email already registered");
        }

	}

}
