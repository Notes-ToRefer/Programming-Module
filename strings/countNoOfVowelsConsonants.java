package com.jspiders.strings;

public class countNoOfVowelsConsonants {
	public static void main(String[] args) {
		 String s = "abcdE@123";
		 int vc = 0, cc = 0;
		 
		 s=s.toLowerCase();
		 
		 for(int i =0;i<=s.length()-1;i++)
		 {
			 char ch = s.charAt(i);
			 if(Character.isAlphabetic(ch))
			 {
				 if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
				 {
					 vc++;
				 }
				 else
				 {
					 cc++;
				 }
			 }
		 }
		 System.out.println("No of Vowels: "+vc);
		 System.out.println("No of Consonants: "+cc);
	}
}
