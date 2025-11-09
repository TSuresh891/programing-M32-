package com;

import java.util.Scanner;

public class RemoveElement {
	public static void main(String[] args) {
		Scanner scan= new Scanner(System.in);
		int[] arr=ArrayOperations.readArray();
		System.out.println("enter index to remove");
		int index=scan.nextInt();
		if(index<0 || index>=arr.length)
			System.out.println("Invalid index");
		else {
			for(int i=index;i<arr.length-1;i++) {
				arr[i]=arr[i+1];
			}
			arr[arr.length-1]=0;
		}
		ArrayOperations.displayArray(arr);
		
	}

}
