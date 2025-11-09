package array_Day1;

import java.util.Scanner;
//Take character i/p from user and print
public class Program_3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size");
		int size=sc.nextInt();
		
		char[] ch=new char[size];
		
		for(int i=0;i<ch.length;i++) {
			ch[i]=sc.next().charAt(0);
		}
		System.out.println("----------------------");
		for(int j=0;j<ch.length;j++) {
			System.out.println(ch[j]);
		}
	}

}
