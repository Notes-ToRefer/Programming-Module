package numbersystem;

import java.util.Scanner;

public class decimaltobinary 
{
	public static void main(String[] args) {
		
		Scanner scn = new Scanner(System.in);
		System.out.println("The the value to be converted : ");
		int n = scn.nextInt();
		System.out.println(decToBin(n));
		
	}
	public static String decToBin(int n)
	{
		String bin = "";
		int dec = n;
		while(dec>0)
		{
			int rem  = dec % 2;
			bin = rem + bin;
			dec = dec /2;
		}
		return bin;
	}

}
