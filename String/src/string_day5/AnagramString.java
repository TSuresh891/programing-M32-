package string_day5;

import java.util.Scanner;

public class AnagramString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String1 ");
		String str1 = sc.nextLine();
		System.out.println("Enter the string2");
		String str2 = sc.nextLine();
		boolean result = isAnagram(str1, str2);
		if (result == true)
			System.out.println("Strings are anagram");
		else
			System.out.println("Strings are not anagram");
	}

	public static boolean isAnagram(String str1, String str2) {
		int[] c1 = countFrequency(str1);
		int[] c2 = countFrequency(str2);

		for (int i = 0; i < c1.length; i++) {
			if (c1[i] != c2[i])
				return false;
		}
		return true;
	}

	public static int[] countFrequency(String str) {
		int[] count = new int[26];

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch >= 'A' && ch <= 'Z')
				count[ch - 65]++;
			else if (ch >= 'a' && ch <= 'z')
				count[ch - 97]++;
		}
		return count;
	}

}
