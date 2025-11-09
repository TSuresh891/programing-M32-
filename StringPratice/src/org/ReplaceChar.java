package org;

import java.util.Arrays;

public class ReplaceChar {
	public static void main(String[] args) {
		int index=2;
		char ch='a';
		String s="Suresh";
		char[] c=s.toCharArray();
		for(int i=0;i<s.length();i++) {
			if(i==index) {
				c[i]=ch;
			}
			
		}
//		System.out.println(Arrays.toString(c));
		System.out.println(new String(c));
				
	}

}
