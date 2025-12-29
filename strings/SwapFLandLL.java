package com.jspiders.strings;

import java.util.Arrays;

public class SwapFLandLL {
	public static void main(String[] args) {
		String s = "Thanos was Right";
		char[] ch = s.toCharArray();
		int f = 0;
		for (int i = 0; i <= ch.length - 1; i++) {
			if (i == 0 || ch[i - 1] == ' ') {
				f = i;
			} else if (ch.length - 1 == i || ch[i + 1] == ' ') {
				char temp = ch[i];
				ch[i] = ch[f];
				ch[f] = temp;
			}
		}
		System.out.println(ch);
	}

}
