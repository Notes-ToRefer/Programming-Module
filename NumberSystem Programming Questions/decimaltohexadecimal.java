package numbersystem;

public class decimaltohexadecimal 
{
	public static void main(String[] args) {
		int dec= 31;
		System.out.println(decToHex(dec));
	}
	public static String decToHex(int n)
	{
		int dec = n;
		String hex = "";
		while(dec>0)
		{
			int rem = dec%16;
			if(dec>9)
			{
				hex = (char)(rem + 55)+hex;
			}
			else
			{
				hex  = rem +hex;
			}
			dec = dec/16;
		}
		return hex;
	}
	

}
