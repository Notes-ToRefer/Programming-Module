package com.jpsiders.arrays;

public class program2 {
	public static void main(String[] args) {
		int a[]=new int[] {3,4,5,2,1};
		int small = a[0];
		
		for(int i = 0;i<=a.length-1;i++)
		{
			if( a[i]<small)
			{
				small = a[i];
			}
		}
		System.out.println(small);
	}
}
