package com.jpsiders.arrays;

public class program3 {
	public static void main(String[] args) {
		int a[]=new int[] {1,2,3,4,5,6,7,8,9};
		for(int i = 0;i<=a.length-1;i++)
		{
			if(a[i]%2==0)
			{
				System.out.println(a[i]);
			}
		}
	}
}
