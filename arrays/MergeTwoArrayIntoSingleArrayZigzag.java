package com.jpsiders.arrays;

import java.util.Arrays;

public class MergeTwoArrayIntoSingleArrayZigzag 
{
	public static void main(String[] args) 
	{
		int a[]= {10,20,30,40,50};
		int b[]= {100,200,300,400,500,600};
		
		int[] newArr = zigZag(a,b);
		
		System.out.println(Arrays.toString(newArr));
	}
	public static int[] zigZag(int a[], int b[])
	{
		int[] c = new int[a.length+b.length];
		int j=0,k=0,i=0;
		
		while(i<=a.length-1 && j<=b.length-1)
		{
			c[k++] = a[i++];
			
			c[k++] = b[j++];
		}
		
		while(i<=a.length-1)
		{
			c[k++]=a[i++];
		}
		while(j<=b.length-1)
		{
			c[k++]=b[j++];
		}
		
		return c;
	}
}
