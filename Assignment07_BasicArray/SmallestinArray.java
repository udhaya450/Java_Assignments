package com.java.Assignment07_BasicArray;

// 2.Write a program to find the smallest number in an array.

public class SmallestinArray {

	public static void main(String[] args) {
		int[] arr= {44,23,53,14,59};
		int smallest=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(smallest>arr[i]) {
				smallest=arr[i];
			}
		}
		System.out.println("Largest element in the array is :"+smallest);

	}

}
