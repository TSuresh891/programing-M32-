package day_1;

import java.util.Scanner;

/**Q)WAJP to find the count of vowels and consonants**/          
public class CountVowelsConsonants {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("enter the String");
		String s=scan.nextLine();
		int vowels=0;
		int consonants=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)>='A' && s.charAt(i)<='z') {
				char ch=s.charAt(i);
				if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'||
						ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
					vowels++;
				else
					consonants++;
			}
		}
		System.out.println("Count of Vowels "+vowels);
		System.out.println("Count of consonants "+consonants);
	}
}
