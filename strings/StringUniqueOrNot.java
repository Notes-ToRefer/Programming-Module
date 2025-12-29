package com.jspiders.strings;

import java.util.HashSet;

public class StringUniqueOrNot {
	public static void main(String[] args) {
		String s = "ABcd";

		System.out.println(isUnique(s) ? "Its a Unique String" : "its not a unique String");

	}
// 1st Approach
//	public static boolean isUnique(String s) {
//		s = s.toLowerCase();
//
//		char ch[] = s.toCharArray();
//		boolean bch[] = new boolean[s.length()];
//
//		for (int i = 0; i <= ch.length - 1; i++) {
//			if (bch[i] == false) {
//				int count = 1;
//				for (int j = i + 1; j <= ch.length - 1; j++) {
//					if (ch[i] == ch[j]) {
//						count++;
//						bch[j] = true;
//					}
//				}
//				if (count > 1) {
//					return false;
//				}
//			}
//		}
//		return true;
//	}
	
	//2nd APPROACH
//	public static boolean isUnique(String s)
//	{
//		s=s.toLowerCase();
//		
//		for(int i = 0;i<=s.length()-1;i++)
//		{
//			for(int j=i+1;j<=s.length()-1;j++)
//			{
//				if(s.charAt(i)==s.charAt(j))
//				{
//					return false;
//				}
//			}
//		}
//		return true;
//	}
	//3RD APPROACH
	public static boolean isUnique(String s)
	{
		HashSet<Character> hs = new HashSet<>();
		for(int i = 0;i<=s.length()-1;i++)
		{
			char ch = s.charAt(i);
			
			if(hs.contains(ch))
			{
				return false;
			}
			else
			{
				hs.add(ch);
			}
		}
		return true;
	}
}
