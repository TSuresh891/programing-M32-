package com;

import java.util.Scanner;

public class StringReverceMeaning {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String str =" "+sc.nextLine();
		String s = "";
		char temp;

		for (int i = str.length() - 1; i >= 0; i--) {
			if (str.charAt(i) == ' ') {
				for (int j = i; j<str.length()-1; j++) {
					if(str.charAt(j+1)!=' '){
					char ch = str.charAt(j + 1);
					s = s + ch;
					}
					else
						break;		
				}
				s=s+" ";
			}
			
		}
		System.out.println(s+" ");
	}

}
