package com;

import java.util.Scanner;

public class SwapCharFirstToLastToFirst {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String str = sc.nextLine();
		char[] ch = str.toCharArray();
		System.out.println(isSwap(str));

	}

	public static String isSwap(String str) {
		int f = 0;
		char[] ch = str.toCharArray();

		for (int i = 0; i < ch.length; i++) {
			if ((i == 0) ||ch[i - 1] == ' ')
				f = i;
			if (i == ch.length - 1 || ch[i + 1] == ' ') {
				char temp = ch[i];
				ch[i] = ch[f];
				ch[f] = temp;
			}
		}
		return new String(ch);
	}

}
