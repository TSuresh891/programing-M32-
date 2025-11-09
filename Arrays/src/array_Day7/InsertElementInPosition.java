package array_Day7;

import java.util.Scanner;

import helper_class.*;
public class InsertElementInPosition {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size");
		int size=sc.nextInt();
		int ar[]=new int[size+1];
		System.out.println("Enter the elements in array");
		for(int i=0;i<ar.length-1;i++) {
			ar[i]=sc.nextInt();
		}
	    System.out.println("Enter the position");
	    int pos=sc.nextInt();
	    System.out.println("Enter the element");
	    int ele=sc.nextInt();
	    ar[pos-1]=ele;
	    int j=ar.length-1;
	    while(j>pos-1) {
	    	ar[j+1]=ar[j];
	    	j--;
	    }
	    ArrayOperations.display(ar);
	}

}

