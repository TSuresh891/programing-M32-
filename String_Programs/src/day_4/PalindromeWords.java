package day_4;

import java.util.Scanner;
/**Q)WAJP the palindrome words present in a given string**/
public class PalindromeWords {
	public static void charPalindrome(String word) {
		int i=0;
	    int j=word.length()-1;
	    boolean flag=true;
	    while(i<j) {
	    	if(word.charAt(i)!=word.charAt(j)) {
	    		flag=false;
	    	}
	    	i++;
	    	j--;
	    }
	    if(flag==true)
	    	System.out.println(word);
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("enter the String");
		String s=scan.nextLine();
		String word="";
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)!=' ') {
				word=word+s.charAt(i);
			}
			else if(s.charAt(i)==' ' && s.charAt(i+1)!=' '){
				charPalindrome(word);
				word="";
			}
				
		} 
		charPalindrome(word);
		
	}
}
