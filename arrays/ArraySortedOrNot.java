package com.jpsiders.arrays;

public class ArraySortedOrNot {
	public static void main(String[] args) {
		int a[]= {10,20,30,40,50,30};
		
		if(isAsort(a))
		{
			System.out.println("The Array is Sorted");
		}
		else if(isDsort(a))
		{
			System.out.println("The Array is sorted");
		}
		else
		{
			System.out.println("The Array is not Sorted");
		}
	}
	
	public static boolean isAsort(int a[])
	{
		for(int i=0;i<=a.length-2;i++)
		{
			if(a[i]>a[i+1])
			{
				return false;
			}
		}
		return true;
	}
	public static boolean isDsort(int a[])
	{
		for(int i=0;i<=a.length-2;i++)
		{
			if(a[i]<a[i+1])
			{
				return false;
			}
		}
		return true;
	}
}
