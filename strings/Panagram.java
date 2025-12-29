package com.jspiders.strings;

import java.util.HashSet;

public class Panagram {
	public static void main(String[] args) {
		
		String s = "ABCDefghijklmnopqrstuvwxyz1234";
		
		System.out.println((isPanagram(s))?"Its a Panagram String":"Its not a Panagram String");
	}
	public static boolean isPanagram(String s)
	{
		
		HashSet<Character> hs = new HashSet<>();
		
		for(int i = 0;i<=s.length()-1;i++)
		{
			char ch = s.charAt(i);
			
			if(Character.isAlphabetic(ch))
			{
				hs.add(ch);
			}
		}
		return hs.size() == 26;
	}
}
