package numbersystem;

public class factorial {

	public static void main(String[] args)
	{
		int n = 6;
		
		int fact = isfactorial(n);
		System.out.println(fact);
	}
	static int isfactorial(int n)
	{
		int fact = 1;
		for(int i =2; i<=n;i++)
		{
			fact = fact*i;
		}
		return fact;
	}
}
