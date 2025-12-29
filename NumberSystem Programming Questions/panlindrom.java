package numbersystem;

public class panlindrom {

	public static void main(String[] args)
	{
		int n = 121;
		if(isPalindrome(n))
			System.out.println("its a palindrome");
		else
			System.out.println("its not a palindrome");
	}
	public static boolean isPalindrome(int n)
	{
		int rev = 0;
		int org = n;
		while(n>0)
		{
			int rem = n%10;
			rev = rev*10+rem;
			n = n/10;
		}
		return  org==rev;
	}
}
