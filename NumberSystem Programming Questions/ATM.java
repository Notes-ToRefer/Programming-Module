package numbersystem;

public class ATM 
{
	public static void main(String[] args) 
	{
		double bal = 20000;
		double wamt= 15000;
		
		if(bal>=wamt)
		{
			System.out.println("Withdrawal is successful");
			System.out.println("The Remaaining Amount is : "+(bal-wamt));
		}
		else
		{
			System.out.println("Withdrawal failed");
		}
		
	}

}
