package array_Day2;

import java.util.Scanner;

public class EvenIndexValue {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size");
		int size=sc.nextInt();
		
		int[] ar=new int[size];
		
		for(int i=0;i<ar.length;i++) {
			ar[i]=sc.nextInt();
		}
		
		for(int j=0;j<ar.length;j++) {
			if(j%2==0)
				System.out.println(ar[j]);
		}
	}

}
