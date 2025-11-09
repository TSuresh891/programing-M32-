package org;

public class PrintPalindromeWOrdsOnly {
	public static void main(String[] args) {
		String s1="madam arora teaches malayalam";
		String[] str=s1.split(" ");
		for(int i=0;i<str.length;i++) {
		   boolean	flag=isPalindrome(str[i]);
		   if(flag)
			   System.out.println(str[i]);
		}
	}

	private static boolean isPalindrome(String s) {
		int i=0;
		int j=s.length()-1;
		while(i<j) {
			if(s.charAt(i)!=s.charAt(j))
				return false;
			i++;
			j--;
		}
		return true;
	}

}
