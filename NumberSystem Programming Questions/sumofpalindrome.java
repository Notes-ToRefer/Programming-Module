package numbersystem;

public class sumofpalindrome {

	public static void main(String[] args)
	{
		int sum = 0;
		for(int i = 1;i<=1000;i++)
		{
			if(isPallindrome(i))
			{
				sum  = sum + i;
				//System.out.println(i);
			}
		}
		System.out.println(sum);
	}
	public static boolean isPallindrome(int n)
	{
		int temp = n;
		int rev = 0;
		
		while(n>0)
		{
			int rem = n%10;
			rev = rev*10 + rem;
			n = n/10;
		}
		return rev == temp;
	}
}
