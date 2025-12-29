package com.jpsiders.arrays;

public class MostRepeatedElement {
	public static void main(String[] args) {
		int a[]= {10,20,10,30,20,10};
		boolean b[]=new boolean[a.length];
		int maxFreq=0;
		int mostRepEl=0;
		
		for(int i = 0;i<=a.length-1;i++)
		{
			if(b[i]==false)
			{
				int count=1;
				for(int j=i+1;j<=a.length-1;j++)
				{
					if(a[i]==a[j])
					{
						count++;
						b[j]=true;
					}
				}
				if(count>maxFreq)
				{
					maxFreq=count;
					mostRepEl=a[i];
				}
			}
		}
		System.out.println("The Most Repeated element in the array is "+mostRepEl);
	}
}
