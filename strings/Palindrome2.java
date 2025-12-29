package com.jspiders.strings;

public class Palindrome2 {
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
		int i = 0,j=s.length()-1;
		
		while(i<j)
		{
			if(s.charAt(i)!=s.charAt(j))
			{
				return false;
			}
			
			i++;j--;
		}
		return true;
	}
}