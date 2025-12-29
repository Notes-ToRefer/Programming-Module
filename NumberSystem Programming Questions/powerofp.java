package numbersystem;

public class powerofp {

	public static void main(String[] args)
	{
		int n = 4, p = 2;
		
		int result = ispow(n,p);
		System.out.println(result);
	}
	static int ispow(int n,int p)
	{
		int pow = 1;
		for(int i =1; i<=p;i++)
		{
			pow = pow*n;
		}
		return pow;
	}
}
