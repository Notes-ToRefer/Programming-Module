package com.jspiders.strings;

public class reverseString {
	public static void main(String[] args) {
		
		String s = "abc";
		
		System.out.println(reverse(s));
		
		
	}
	public static String reverse(String s)
	{
		String rev = "";
		for(int i = s.length()-1;i>=0;i--)
		{
			char ch = s.charAt(i);
			rev = rev+ch;
		}
		
		return rev;
	}
}
