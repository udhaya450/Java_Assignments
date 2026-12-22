package com.java.Assignment07_BasicArray;

// 1.Write a program to find the largest number in an array.

public class FindLargestinArray {

	public static void main(String[] args) {
		int[] arr= {10,25,33,50,9};
		int largest=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(largest<arr[i]) {
				largest=arr[i];
			}
		}
		System.out.println("Largest element in the array is :"+largest);

	}

}
