package com;

import java.util.Scanner;

public class LargestString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String s = sc.nextLine();
		
		char[] ch =s.toCharArray();
		String larg = "";

		for (int i = 0; i < ch.length; i++) {
			String s2 = "";
			for (int j = i; ch[j] != ' '; j++) {
				s2 = s2 + ch[j];
				i++;
				if(ch[j]==' ')
					break;
			}
			if (s2.length() > larg.length())
				larg = s2;
		}
		System.out.println(larg);

	}
	

}
