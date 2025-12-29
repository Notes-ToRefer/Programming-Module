package numbersystem;

public class Armstrongnumber 
{
	public static void main(String[] args) 
	{
		int n = 153;
		System.out.println((isArmStrong(n))?"Its a Armstrong number":"its not an Armstrong Number");
	}
	public static boolean isArmStrong(int n)
	{
		int temp = n,sum = 0;
		int cd = countDigits(n);
		while(n>0)
		{
			int rem = n%10;
			int pow = power(rem,cd);
			sum = sum+pow;
			n = n/10;
		}
		return sum == temp;
	}
	public static int countDigits(int n)
	{
		int count = 0;
		
		while(n>0)
		{
			//int rem = n%10;
			count = count +1;
			n = n/10;
		}
		return count;
	}
	public static int power(int n, int p)
	{
		int pow = 1;
		for(int i = 1;i<=p;i++)
		{
			pow = pow * n;
		}
		return pow;
	}
	
}
