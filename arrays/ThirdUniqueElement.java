package com.jpsiders.arrays;

public class ThirdUniqueElement 
{
	public static void main(String[] args) {
		int a[]= {10,20,10,30,40,30,20,40,50,90,70,100};
		boolean b[]=new boolean[a.length];
		int Duplelement=0;
		
		for(int i=0;i<=a.length-1;i++)
		{
			if(b[i]==false)
			{
				int count =1;
				for(int j=i+1;j<=a.length-1;j++)
				{
					if(a[i]==a[j])
					{
						count++;
						b[j]=true;
					}
				}
				if(count==1)
				{
					Duplelement++;
					//System.out.println(a[i]);
					if(Duplelement==3)
					{
						System.out.println(a[i]);
						break;
					}
				}
			}
		}
	}
}
