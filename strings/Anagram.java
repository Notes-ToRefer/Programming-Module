package com.jspiders.strings;

import java.util.Arrays;

public class Anagram {
	public static void main(String[] args) {
		String s1 = "CAT";
		String s2 = "ACT";
		
		System.out.println(isAnagram(s1,s2)?"Its a Anagram":"its not a Anagram String");
	}
	public static boolean isAnagram(String s1,String s2)
	{
		s1 = s1.toLowerCase();
		s2 = s2.toLowerCase();
		
		char []ch1 = s1.toCharArray();
		char []ch2 = s2.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		
		return Arrays.equals(ch1, ch2);
	}
}
