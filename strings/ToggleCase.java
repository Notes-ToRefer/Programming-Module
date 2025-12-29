package com.jspiders.strings;

public class ToggleCase {
	public static void main(String[] args) {
		String s = "AbCdEf@123";
		
		String result = ToChangeCase(s);
		
		System.out.println(result);
		
	}
	public static String ToChangeCase(String s)
	{
		String result = "";
		
		for(int i = 0;i<=s.length()-1;i++)
		{
			char ch = s.charAt(i);
			
			if(Character.isUpperCase(ch))
			{
				result = result+Character.toLowerCase(ch);
			}
			else if(Character.isLowerCase(ch))
			{
				result = result + Character.toUpperCase(ch);
			}
			else
			{
				result = result+ch;
			}
		}
		return result;
	}
}
