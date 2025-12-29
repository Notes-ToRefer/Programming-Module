package com.jspiders.strings;


public class Palindrome {
	public static void main(String[] args) {
		 String s = "MadaM";
		 
		 System.out.println((isPalindrome(s))?"its is a palindrome":"no is not a palidrome");
	}
	
	public static boolean isPalindrome(String s)
	{
		String rev = "";
		for(int i = s.length()-1;i>=0;i--)
		{
			char ch = s.charAt(i);
			rev = rev + ch;
		}
		
		return rev.equals(s);
	}
}
