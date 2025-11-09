package array_Day5;

import java.util.Scanner;

public class InsertInSameArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size");
		int size=sc.nextInt();
		int ar[]=new int[size+1];
		System.out.println("Enter the elements into array");
		for(int i=0;i<ar.length-1;i++) {
			ar[i]=sc.nextInt();
		}
		System.out.println("Print the elements in array");
		for(int i=0;i<ar.length;i++) {
			System.out.println(ar[i]+" ");
		}
		System.out.println("Enter the index");
		int index=sc.nextInt();
		System.out.println("Enter the element");
		int ele=sc.nextInt();
		for(int j=ar.length-1;j>index;j--) {
			ar[j]=ar[j-1];
		}
		ar[index]=ele;
		System.out.println("Printing newly generated array");
		for(int i=0;i<ar.length;i++) {
			System.out.print(ar[i]+" ");
		}
	}

}
