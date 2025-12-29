package numbersystem;

public class countodddigits {

	public static void main(String[] args)
	{
		int n = 1234;
		System.out.println(countOfOddDigits(n));
	}
	public static int countOfOddDigits(int n)
	{
		int count = 0;
		while(n>0)
		{
			int rem = n%10;
			if(rem%2!=0)
				count = count+1;
			n = n/10;
		}
		
		return count;
	}
}
