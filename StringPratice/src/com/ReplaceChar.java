package com;

import java.util.Scanner;

public class ReplaceChar {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
		String str=sc.nextLine();
		System.out.println("Enter the element");
		char ele=sc.next().charAt(0);
		
		replace(str,ele);
	}
	public static void replace(String s,char ele) {
		char[] ch=s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(ch[i]==ele)
			ch[i]='@';
		}
		System.out.println(ch);
	}
}