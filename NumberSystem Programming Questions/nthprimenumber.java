package numbersystem;

public class nthprimenumber 
{
	public static void main(String[] args) {
		
		int n = 10;
		int i = 2;
		int count = 0;
		while(true)
		{
			if(isPrime(i))
			{
				count++;
				if(count==n)
					break;
			}
			i++;
		}
		System.out.println(i);
	}
	public static boolean isPrime(int n)
	{
		if(n<=1)
			return false;
		for(int i =2;i<=n/2;i++)
		{
			if(n%i==0)
				return false;
		}
		return true;
	}
}
