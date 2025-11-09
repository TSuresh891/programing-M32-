package com;

public class Splite {
	public static void main(String[] args) {
		String s1="i am happy because of i got government job";
		String[] str=s1.split(" ");
		String largest=str[0];
		String smallest=str[1];
		for(int i=1;i<str.length;i++) {
			if(str[i].length()>largest.length())
				largest=str[i];
			else {
				if(str[i].length()<smallest.length())
					smallest=str[i];
			}
		}
		System.out.println("largest word -----> "+largest);
		System.out.println("Smallest word ----> "+smallest);
	}

}
