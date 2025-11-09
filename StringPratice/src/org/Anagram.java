package org;

public class Anagram {
	public static void main(String[] args) {
		String s1="listen";
		String s2="silent";
//	     boolean flag=isAnagram(s1,s2);
	     if(isAnagram(s1, s2))
	    	 System.out.println("the strings are anagram");
	     else
	    	 System.out.println("The strings are not anagram");
	}

	private static boolean isAnagram(String s1, String s2) {
		boolean flag=true;
		int count1[]= new int[26];
		  for(int i=0;i<s1.length();i++) {
			 char ch=s1.charAt(i);
			  if(ch>='a' && ch<='z') {
				  count1[ch-97]++;
			  }
			  else if(ch>='A' && ch<='Z') {
				  count1[ch-65]++;
			  }
		  }
		  int count2[]= new int[26];
		  for(int i=0;i<s2.length();i++) {
			  char ch=s2.charAt(i);
			  if(ch>='a' && ch<='z') {
				  count2[ch-97]++;
			  }
			  else if(ch>='A' && ch<='Z') {
				  count2[ch-65]++;
			  }
		  }
		  for(int i=0;i<count1.length;i++) {
			  if(count1[i]!=count2[i])
				  return false;
		  }
		  return true;
		
	}
	

}
