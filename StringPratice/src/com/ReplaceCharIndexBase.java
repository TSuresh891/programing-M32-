package com;

import java.util.Scanner;

public class ReplaceCharIndexBase {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String");
		String str=sc.nextLine();
		System.out.println("Enter the index");
		int id=sc.nextInt();
		System.out.println("Enter the char");
		char c=sc.next().charAt(0);
		
		char[] ch=str.toCharArray();
		
		for(int i=0;i<ch.length;i++) {
			if(i==id)
				ch[i]=c;
		}
		System.out.println(ch);
	}

}
