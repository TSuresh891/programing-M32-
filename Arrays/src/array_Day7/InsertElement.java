package array_Day7;

import java.util.Scanner;

public class InsertElement {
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
	    int j=ar.length-1;
	    while(j>pos) {
	    	ar[j]=ar[j-1];
	    	j--;
	    }
	    ar[pos-1]=ele;
	    for(int j1=0;j1<ar.length;j1++) {
			System.out.print(ar[j1]+" ");
		}
	    
	}
	

}
