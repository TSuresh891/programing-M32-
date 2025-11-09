package array_Day2;

import java.util.Scanner;
// Print only the even numbers present
public class PrintEvenNumbers {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size");
		int size=sc.nextInt();
		
		int[] n=new int[size];
		
		for(int i=0;i<n.length;i++) {
			n[i]=sc.nextInt();
		}
		for(int j=0;j<n.length;j++) {
			if(j%2==0)
				System.out.println(n[j]);
			
		}
	}

}
