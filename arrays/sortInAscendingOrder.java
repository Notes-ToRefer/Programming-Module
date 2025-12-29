package com.jpsiders.arrays;

import java.util.Arrays;

public class sortInAscendingOrder {
	public static void main(String[] args) {
		int a[] = {1,8,3,5,99,46,78,33,22,2};
		
		for(int i = 0;i<=a.length-1;i++)
		{
			for(int j = i+1;j<=a.length-1;j++)
			{
				if(a[i]>a[j])
				{
					int temp = a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println("After Sorting");
		System.out.println(Arrays.toString(a));
	}
}
