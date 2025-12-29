package com.jpsiders.arrays;

public class program7 {
	public static void main(String[] args) {
		int a[]= {10,3,5,8};
		
		for(int i =0;i<=a.length-1;i++)
		{
			if(isPrime(a[i]))
			{
				System.out.println(a[i]);
			}
		}
	}
	public static boolean isPrime(int n)
	{
		if(n<=1)
		{
			return false;
		}
		for(int i=2;i<=n/2;i++)
		{
			if(n%i==0)
			{
				return false;
			}
		}
	
		return true;
	}
}
