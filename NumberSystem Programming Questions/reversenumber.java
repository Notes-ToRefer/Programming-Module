package numbersystem;

public class reversenumber {

	public static void main(String[] args)
	{
		int n = 123456789;
		System.out.println(revDigits(n));
	}
	public static int revDigits(int n)
	{
		int rev = 0;
		while(n>0)
		{
			int rem = n%10;
			rev = rev*10+rem;
			n = n/10;
		}
		return rev;
	}
}
