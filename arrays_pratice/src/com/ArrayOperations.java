package com;

import java.util.Scanner;

public class ArrayOperations {
	public static int[] readArray() {
		Scanner scan=new Scanner(System.in);
		System.out.println("enter the size");
		int size=scan.nextInt();
	    int[] arr=new int[size];
	    System.out.println("enter element into array");
	    for(int i=0;i<arr.length;i++) {
	    	arr[i]=scan.nextInt();
	    }
	    return arr;
	}
	public static void displayArray(int arr[]) {
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}

}
