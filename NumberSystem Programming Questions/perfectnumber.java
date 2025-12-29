package numbersystem;
class perfectnumber
{
	public static void main(String[] args)
	{
		int n = 6;
		
		isperfect(n);
		
	}
	static void isperfect(int n)
	{
		int sum = 0;
		for(int i = 1;i<=n/2;i++)
		{
			if(n%2==0)
			{
				sum = sum+i;
			}
			
		}
		if(sum==n)
		{
			System.out.println("perfect number");
		}
		else 
		{
			System.out.println("its not a perfect Number");
		}
	}
}