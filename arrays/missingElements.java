package com.jpsiders.arrays;

public class missingElements {
	public static void main(String[] args) {
		int a[] = {4,8,9,10,12,1,20};
		int big = a[0];
		int small = a[0];
		
		for(int i = 0;i<=a.length-1;i++)
		{
			if(a[i]>big)
			{
				big = a[i];
			}
			if(a[i]<small)
			{
				small = a[i];
			}
		}
		
		for(int i = small;i<=big;i++)
		{
			if(missing(i,a))
			{
				System.out.println(i);
			}
		}
	}
	public static boolean missing(int n,int a[])
	{
		for(int i = 0;i<=a.length-1;i++)
		{
			if(a[i]==n)
				return false;
		}
		return true;
	}
}
