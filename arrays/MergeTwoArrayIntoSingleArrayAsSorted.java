package com.jpsiders.arrays;

import java.util.Arrays;

public class MergeTwoArrayIntoSingleArrayAsSorted {
	public static void main(String[] args) {
		int a[]={10,20,30,40,50};
		int b[]	= {100,200,300,400,500,600,700};
		
		int[] newArr = mergeSorted(a,b);
		
		System.out.println(Arrays.toString(newArr));
		
	}
	public static int[] mergeSorted(int[]a,int[]b)
	{
		int c[] = new int[a.length+b.length];
		
		int k=0,i=0,j=0;
		
		while(i<=a.length-1 && j<=b.length-1)
		{
			if(a[i]<b[j])
			{
				c[k++]=a[i++];
			}
			else
			{
				c[k++]=b[j++];
			}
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
