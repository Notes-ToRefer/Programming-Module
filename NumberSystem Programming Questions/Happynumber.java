package numbersystem;

public class Happynumber 
{
	public static void main(String[] args) 
	{
		int n = 44;
		System.out.println((isHappyNumber(n))?"yes its an Happy Number ":"Its not a Happy Number");
	}
	public static boolean isHappyNumber(int n)
	{
		while(n>=10)
		{
			int sum = 0;
			while(n>0)
			{
				int rem  = n%10;
				sum = sum + (rem*rem);
				n = n/10;
			}
			n = sum;
		}
		return n==1;
	}

}
