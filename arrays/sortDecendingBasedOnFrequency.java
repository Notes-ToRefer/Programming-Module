package com.jpsiders.arrays;

import java.util.Map.Entry;
import java.util.TreeMap;

public class sortDecendingBasedOnFrequency {
	public static void main(String[] args) {
		int a[] = {10,30,20,40,20,10,20};
		
		boolean b[] = new boolean[a.length];
		
		TreeMap<Integer, Integer>m = new TreeMap<Integer, Integer>((i1,i2)->
		{
			if(i1<i2)
			{
				return 1;
			}
			else if(i1>i2)
			{
				return -1;
			}
			else
			{
				return -1;
			}
		});
		for(int i = 0;i<=a.length-1;i++)
		{
			if(b[i]==false)
			{
				int count = 0;
				
				for(int j = 0;j<=a.length-1;j++)
				{
					if(a[i]==a[j])
					{
						count++;
						b[j]=true;
					}
				}
				m.put(count, a[i]);
			}
						
		}
		
		for(Entry<Integer, Integer> entry:m.entrySet())
		{
			System.out.println(entry.getValue()+" - "+entry.getKey());
		}
	}
}
