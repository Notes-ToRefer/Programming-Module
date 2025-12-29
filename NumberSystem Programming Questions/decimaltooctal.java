package numbersystem;

public class decimaltooctal 
{
	public static void main(String[] args) {
		int n = 16;
		System.out.println(decToOct(n));
		
	}
	public static String decToOct(int n)
	{
		String Oct = "";
		int dec = n;
		while(dec>0)
		{
			int rem = dec%8;
			Oct = rem + Oct;
			dec = dec/8;
		}
		return Oct;
	}

}
