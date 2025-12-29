package com.jpsiders.arrays;

public class program8linearsearch {

	public static void main(String[] args) {
		int a[]= {10,20,30,40,50,60,70};
		int target = 50;
		
		int index = linearSearch(target,a);
		
		if(index==-1)
		{
			System.out.println("The Element is not present in the Array");
		}
		else
		{
			System.out.println("The Element is present in the index of "+index+" in the Array");
		}
	}
	public static int linearSearch(int target,int a[])
	{
		for(int i = 0;i<=a.length-1;i++)
		{
			if(a[i]==target)
			{
				return i;
			}
		}
		return -1;
	}
}
