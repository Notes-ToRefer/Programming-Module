package numbersystem;

public class neonnumber {

	public static void main(String[] args)
	{
		int n = 9;
		if(isNeon(n))
		{
			System.out.println("Its a Neon Number");
		}
		else
		{
			System.out.println("Its not an Neon number");
		}
	}
	public static boolean isNeon(int n)
	{
		int sum = 0;
		int sq = n*n;
		while(sq>0)
		{
			int rem = sq%10;
			sum = sum+rem;
			sq = sq/10;
		}
		return n==sum;
	}
}
