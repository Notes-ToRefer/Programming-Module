package com.jpsiders.arrays;

import java.util.Arrays;
import java.util.HashSet;

public class NthBiggestAndSmallestElement {
	public static void main(String[] args) {
		
		int a[]= {20,40,30,10,50};
		int n = 3;
		int nums[] = removeDuplicates(a);
		
		Arrays.sort(nums);
		
		System.out.println(nums[n-1]+" Smallest");
		System.out.println(nums[nums.length-n]+" biggest");
	}
	static int[] removeDuplicates(int a[])
	{
		HashSet<Integer> hs = new HashSet<>();
		
		for(int i = 0;i<=a.length-1;i++)
		{
			hs.add(a[i]);
		}
		
		int b[] = new int[hs.size()];
		int i = 0;
		
		for(int ele : hs)
		{
			b[i]=ele;
			i++;
		}
		
		return b;
	}
	
}
