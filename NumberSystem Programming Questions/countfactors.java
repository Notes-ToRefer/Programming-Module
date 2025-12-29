package numbersystem;

public class countfactors {

	public static void main(String[] args)
	{
		int num = 6;
		int count = 0;
		for(int i = 1;i<=num/2;i++)
		{
			if(num%i==0)
			{
				count = count+1;
			}
		}
		count = count+1;
		System.out.println("the count of the factors of "+num+" is "+count);
	}
}
