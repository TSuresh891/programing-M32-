package day_1;

import java.util.Scanner;

public class Program1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the row size ");
		int rows=sc.nextInt();
		System.out.println("Enter the colums size ");
		int columns=sc.nextInt();
		
		int[][] arr=new int[rows][columns];
		
		System.out.println("Enter the elemnts in array ");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
	}

}
