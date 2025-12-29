package numbersystem;

public class fibonacciseries 
{
	public static void main(String[] args) {
		int n = 10;
		Fibo(n);
	}
	public static void Fibo(int n)
	{
		int f1 = 0,f2 = 1, f3 = 0;
		if(n==1)
		{
			System.out.println(f1);
			return;
		}
		else if(n==2)
		{
			System.out.println(f1+" "+f2);
			return;
		}
		for(int i = 1;i<n;i++)
		{
			System.out.println(f1);
			f3=f1+f2;
			f1=f2;
			f2=f3;
		}
		
	}

}
