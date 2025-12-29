package com.jpsiders.arrays;

public class program5 {
	public static void main(String[] args) {
		int a[]=new int[] {1,3,5,6,16,11,2,9};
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
		int sum = big + small;
		
		System.out.println((isPrime(sum))?"The sum Biggest and smallest number in the array is Prime":"the sum of biggest and smallest element is not prime");
	}
	public static boolean isPrime(int n)
	{
		if(n<=1)
			return false;
		for(int i =2;i<=n/2;i++)
		{
			if(n%i==0)
				return false;
		}
		return true;
	}
}
