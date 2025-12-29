package com.jspiders.strings;

public class RemoveExtraSpace {
	public static void main(String[] args) {
		String s = "             Thanos             Was            Right            ";
		
		String s1 = s.trim().replaceAll("\s+"," ");
		
		System.out.println(s1);
	}
}
