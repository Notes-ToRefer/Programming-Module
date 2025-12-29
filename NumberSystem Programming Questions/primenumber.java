package numbersystem;

public class primenumber
{
	public static void main(String[] args)
	{
		int n = 1;
		
		boolean res = isPrime(n);
		
		if(res==true)
		{
			System.out.println("its a prime Number");
		}
		else
		{
			System.out.println("its not a prime Number");
		}
	}
	static boolean isPrime(int n)
	{
		if(n<=1)
			return false;
		for(int i=2;i<=n/2;i++)
		{
			if(n%i==0)
				return false;
		}
		return true;
	}
	
}
