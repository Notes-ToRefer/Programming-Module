package numbersystem;

public class ArmstrongAlternativeApproach 
{
	public static void main(String[] args)
	{
		int n = 153;
		String s = n+"";
		int cd = s.length();
		
		int sum = 0; int temp = n;
		while(n>0)
		{
			int rem = n%10;
			int pow = (int)Math.pow(rem, cd);
			sum  = sum+pow;
			n = n/10;
		}
		
		System.out.println((temp==sum)?"its a Armstrong Number":"Its not a Armstrong Number");
	}

}
