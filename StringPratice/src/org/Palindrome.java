package org;

public class Palindrome {
	public static void main(String[] args) {
		String s="aabbjaa";
		boolean flag=true;
		int i=0;
		int j=s.length()-1;
		while(i<j) {
			if(s.charAt(i)!=s.charAt(j)) {
				flag=false;
				break;
			}
			i++;
			j--;
		}
		if(flag)
			System.out.println("palindrome");
		else
			System.out.println("not palindrome");
		
	}

}
