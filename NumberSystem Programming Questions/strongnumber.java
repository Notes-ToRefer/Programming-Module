package numbersystem;

public class strongnumber {

	public static void main(String[] args)
	{
		int n = 145;
		if(isStrong(n))
			System.out.println("Strong Number");
		else
			System.out.println("not a Strong number");
	}
	public static boolean isStrong(int n)
	{
		int temp = n , sum = 0;
		
		while(n>0)
		{
			int rem = n%10;
			int fact = Factorial(rem);
			sum = sum+fact;
			n = n/10;
		}
		return temp == sum;
	}
	public static int Factorial(int n)
	{
		int fact = 1;
		for(int i=n;i>=1;i--)
		{
			fact = fact*i;
		}
		return fact;
	}
	
}
