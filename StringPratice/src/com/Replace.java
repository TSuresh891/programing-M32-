package com;

import java.util.Scanner;

public class Replace {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
		String str=sc.nextLine();
		System.out.println("Enter the index");
		int id=sc.nextInt();
		System.out.println("Enter the element");
		char ele=sc.next().charAt(0);
		
		replace(str,id,ele);
		
	}
	public static void replace(String s,int id,char ele) {
		char[] ch=s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(i==id)
			ch[i]=ele;
		}
		System.out.println(ch);
	}

}
