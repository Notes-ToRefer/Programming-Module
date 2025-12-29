package com.jspiders.strings;

public class OccuranceOfEachCharInString {
	public static void main(String[] args) {
		
		String s= "Abacd";
		s=s.toLowerCase();
		
		char ch[]= s.toCharArray();
		boolean b[]=new boolean[s.length()];
		
		for(int i = 0;i<=ch.length-1;i++)
		{
			if(b[i]==false)
			{
				int count = 1;
				for(int j = i+1;j<=ch.length-1;j++)
				{
					if(ch[i]==ch[j])
					{
						count++;
						b[j]=true;
					}
				}
				System.out.println(ch[i]+"-->"+count);
			}
		}
	}
}
