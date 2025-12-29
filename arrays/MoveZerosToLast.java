package com.jpsiders.arrays;

import java.util.Arrays;

public class MoveZerosToLast {
	public static void main(String[] args) {
		int a[] = { 2, 4, 0, 5, 0, 2, 0, 8, 0 };
		int index = 0;

		for (int i = 0; i <= a.length - 1; i++) {
			if (a[i] != 0) {
				a[index] = a[i];
				index++;
			}
		}
		while (index < a.length - 1) {
			a[index] = 0;
			index++;
		}

		System.out.println(Arrays.toString(a));
	}
}
