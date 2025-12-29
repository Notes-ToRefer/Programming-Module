package com.jspiders.strings;

public class Pallindrome {
	public static void main(String[] args) {
		String s = "MADAM";
		if(isPallindrome(s))
		{
			System.out.println("Its a Pallindrome");
		}
		else
		{
			System.out.println("Its not a palindrome");
		}
	}
	public static boolean isPallindrome(String s)
	{
		String s1 =  new StringBuffer(s).reverse().toString();
		return s1.equals(s);
	}
}
