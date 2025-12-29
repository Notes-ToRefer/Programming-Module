package com.jspiders.strings;

public class seperateCharAndDigits {
	public static void main(String[] args) {
		String s = "abcDEf@#$123456";
		String letter = "";
		String digits = "";
		for(int i = 0;i<=s.length()-1;i++)
		{
			char ch = s.charAt(i);
			
			if(Character.isAlphabetic(ch))
			{
				letter = letter+ch;
			}
			else if(Character.isDigit(ch))
			{
				digits = digits+ch;
			}
		}
		
		System.out.println("Digits in the String: "+digits);
		System.out.println("Characters in the String: "+letter);
	}
}
