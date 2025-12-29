package com.jspiders.strings;

import java.util.Arrays;

public class FirstLettertoUC {
	public static void main(String[] args) {
		String s = "tHanos wAs RiGhT";
		
		s=s.toLowerCase();
		
		char ch[]= s.toCharArray();
		
		for(int i = 0;i<=ch.length-1;i++)
		{
			if(i==0||ch[i-1]==' ')
			{
				ch[i]=Character.toUpperCase(ch[i]);
			}
			
		}
		System.out.println(ch);
	}
}
