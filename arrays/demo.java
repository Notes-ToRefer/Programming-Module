package com.jpsiders.arrays;

import java.util.Arrays;

public class demo 
{
	public static void main(String[] args) 
	{
		int a [] = {5,4,88,3,2,1};
		
		if(isAsorted(a))
		{
			System.out.println("its is sorted");
		}
		else if(isDsorted(a))
		{
			System.out.println("its is sorted");
		}
		else
		{
			System.out.println("its not sorted");
		}
	}
	public static boolean isAsorted(int n[])
	{
		int temp[]=n.clone();
		for(int i = 0;i<=temp.length-1;i++)
		{
			for(int j=i+1;j<=temp.length-1;j++)
			{
				if(temp[i]>temp[j])
				{
					int dum = temp[i];
					temp[i]=temp[j];
					temp[j]=dum;
				}
			}
		}
		return Arrays.equals(temp, n);
	}
	public static boolean isDsorted(int n[])
	{
		int temp[]=n.clone();
		for(int i = 0;i<=temp.length-1;i++)
		{
			for(int j=i+1;j<=temp.length-1;j++)
			{
				if(temp[i]<temp[j])
				{
					int dum = temp[i];
					temp[i]=temp[j];
					temp[j]=dum;
				}
			}
		}
		return Arrays.equals(temp, n);
	}
}