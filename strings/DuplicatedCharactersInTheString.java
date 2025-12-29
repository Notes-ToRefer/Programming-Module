package com.jspiders.strings;

public class DuplicatedCharactersInTheString {
	public static void main(String[] args) {
		String s = "AABBCCDFGHHIIJJKiijjkllmnnooopswtyx";
		s=s.toLowerCase();
		char ch[]=s.toCharArray();
		boolean bch[] = new boolean[s.length()];
		
		for(int i=0;i<=ch.length-1;i++)
		{
			if(bch[i]==false)
			{
				int count = 1;
				for(int j = i+1;j<=ch.length-1;j++)
				{
					if(ch[i]==ch[j])
					{
						count++;
						bch[j]=true;
					}
				}
				if(count>1)
				{
					System.out.println(ch[i]+"-->"+count);
				}
			}
		}
		
	}
}
