package com;

import java.util.Scanner;

public class ReplaceCharUserChar {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String");
		String str=sc.nextLine();
		System.out.println("Enter the char");
		char cr=sc.next().charAt(0);
		System.out.println("Enter the char to Replace");
		char c=sc.next().charAt(0);
		
		char[] cha=str.toCharArray();
		
		for(int i=0;i<cha.length;i++) {
			if(cha[i]==cr)
				cha[i]=c;
		}
		
		System.out.println(cha);
	}

}
