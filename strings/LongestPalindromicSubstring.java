package com.jspiders.strings;

public class LongestPalindromicSubstring {
	public static void main(String[] args) {
		String s = "madam";
		s=s.toLowerCase();
		String longestpal = "";
		int longlength = 0;
		
		for(int i = 0;i<=s.length()-1;i++)
		{
			for(int j = i;j<=s.length();j++)
			{
				String sub = s.substring(i,j);
				
				if(isPalindrome(sub))
				{
					if(sub.length()>longlength)
					{
						longlength = sub.length();
						longestpal = sub;	
					}
				}
			}
		}
		System.out.println("The Longest palindrome String is "+longestpal);
	}
	public static boolean isPalindrome(String sub)
	{
		String s = new StringBuffer(sub).reverse().toString();
		return s.equals(sub);
	}
}
