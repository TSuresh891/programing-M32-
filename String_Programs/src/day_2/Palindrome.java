package day_2;

import java.util.Scanner;

/**Q) WAJP to check weather the given string is palindrome or not**/
public class Palindrome {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("enter the String");
		String s=scan.nextLine();
		int i=0;
		int j=s.length()-1;
		boolean flag=true;
		while(i<j) {
			if(s.charAt(i)!=s.charAt(j)) {
				flag=false;
				break;
			}
			i++;
			j--;
		}
		if(flag==true)
			System.out.println("the given String is palindrome");
		else
			System.out.println("the given String is not palindrome");
	}
}
