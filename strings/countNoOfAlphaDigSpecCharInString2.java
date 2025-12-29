package com.jspiders.strings;

public class countNoOfAlphaDigSpecCharInString2 {
	public static void main(String[] args) {
		
		String s = "aB@123";
		
		int ac=0,dc=0,sc=0;
		
		for(int i=0;i<=s.length()-1;i++)
		{
			char ch = s.charAt(i);
			
			if(Character.isAlphabetic(ch))
			{
				ac++;
			}
			else if(Character.isDigit(ch))
			{
				dc++;
			}
			else
			{
				sc++;
			}
			
		}
		System.out.println("No of Alphabets :"+ac);
		System.out.println("No of Digits :"+dc);
		System.out.println("No of Special Characters :"+sc);
	}
}
