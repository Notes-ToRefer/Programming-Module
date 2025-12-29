package numbersystem;

public class singledigitsum {

	public static void main(String[] args) 
	{
		int n = 9875;
		System.out.println("The final Single digit is : "+singleDigitSum(n));
	}
	public static int singleDigitSum(int n)
	{
		while(n>=10)
		{
			n = sumOfDigits(n);
		}
		return n;
	}
	public static int sumOfDigits(int n)
	{
		int sum = 0;
		while(n>0)
		{
			sum = sum+ (n%10);
			n = n/10;
		}
		return sum;
	}
}
