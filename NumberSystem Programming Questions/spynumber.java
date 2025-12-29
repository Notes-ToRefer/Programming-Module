package numbersystem;

public class spynumber {

	public static void main(String[] args)
	{
		int n = 1124;
		if(isSpy(n))
		{
			System.out.println("its a spy number");
		}
		else
		{
			System.out.println("its not a spy number");
		}
	}
	public static boolean isSpy(int n)
	{
		int sum  = 0;
		int prod = 1;
		
		while(n>0)
		{
			int rem = n%10;
			sum = sum + rem;
			prod  = prod*rem;
			n = n/10 ;
		}
		return sum==prod;
	}
	
}

