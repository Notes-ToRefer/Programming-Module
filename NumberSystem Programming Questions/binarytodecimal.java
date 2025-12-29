package numbersystem;

public class binarytodecimal {
	public static void main(String[] args) {
		int bin = 1101;
		System.out.println(binToDec(bin));
		
	}
	public static int binToDec(int n)
	{
		int sum = 0;
		int p = 0;
		while(n>0)
		{
			int rem = n%10;
			int pow = (int)Math.pow(2, p);
			sum = sum + rem*pow;
			n = n/10;
			p++;
		}
		return sum;
	}
	
}
