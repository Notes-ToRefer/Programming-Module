package com.jpsiders.arrays;

import java.util.Arrays;

public class program6 {
	public static void main(String[] args) {
		
		int a[]= {12,45,72,16};
		
		System.out.println("Array before Replacing");
		System.out.println(Arrays.toString(a));
		
		for(int i =0;i<=a.length-1;i++)
		{
			int sum = sumOfDigits(a[i]);
			a[i]=sum;
		}
		
		System.out.println("Array After Replacing");
		System.out.println(Arrays.toString(a));
	}
	public static int sumOfDigits(int n)
	{
		int sum = 0;
		while(n>0)
		{
			sum = sum + n%10;
			n = n/10;
		}
		return sum;
	}
}
