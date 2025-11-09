package array_Day9;

import java.util.Scanner;

import helper_class.ArrayOperations;

public class SumPairElement {
	public static void main(String[] args) {
		int ar[]=ArrayOperations.readArray();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value ");
		int value=sc.nextInt();
		for(int i=0;i<ar.length;i++) {
			for(int j=i+1;j<ar.length;j++) {
				if(ar[i]+ar[j]==value) {
					System.out.println("["+ar[i]+","+ar[j]+"]");
				}
			}
		}
	}

}
