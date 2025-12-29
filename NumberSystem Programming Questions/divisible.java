package numbersystem;

public class divisible {
	public static void main(String[] args)
	{
		int num = 2;
		if(num%3==0 && num%5==0)
		{
			System.out.println("Sanju Weds Geetha");
		}
		else if(num%3==0)
		{
			System.out.println("sanju");
		}
		else if(num%5==0)
		{
			System.out.println("geetha");
		}
		else
		{
			System.out.println("Break Up");
		}
	}
	
}
