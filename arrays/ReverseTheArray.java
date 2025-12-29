package com.jpsiders.arrays;

import java.util.Arrays;

public class ReverseTheArray {
	public static void main(String[] args) {
		int a[]= {10,20,30,40,50};
		
		int rev[] = reverse(a);
		
		System.out.println(Arrays.toString(rev));
	}
	public static int[] reverse(int a[])
	{
		int i = 0, j = a.length-1;
		
		while(i<j)
		{
			int temp = a[i];
			a[i]= a[j];
			a[j]=temp;
			i++;
			j--;
		}
		
		return a;
	}
}
