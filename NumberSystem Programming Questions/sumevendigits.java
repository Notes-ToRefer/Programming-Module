package numbersystem;

public class sumevendigits {

	public static void main(String[] args)
	{
		int n = 234;
		int result = sumOfEvenDigits(n);
		System.out.println("The sum of Even digits for the given number is "+result);
		
	}
	public static int sumOfEvenDigits(int n)
	{
		int sum = 0;
		while(n>0)
		{
			int rem = n%10;
			if(rem%2==0)
			{
				sum = sum + rem;
			}
			n = n/10;
		}
		return sum;
	}
}
