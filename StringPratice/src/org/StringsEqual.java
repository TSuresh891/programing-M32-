package org;

public class StringsEqual {
	public static void main(String[] args) {
		String s1="Suresh";
		String s2="Suresh";
		boolean flag=false;
		for(int i=0;i<s1.length() && i<s2.length();i++) {
			if(s1.charAt(i)==s2.charAt(i)) {
				flag=true;
			}
			else {
				flag=false;
				break;
			}
				
		}
		if(flag==true) {
			System.out.println("Strings are equals");
		}
		else
			System.out.println("String are not equals");
	}

}
