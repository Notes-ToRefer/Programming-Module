package patterns;

public class Assignment8 
{
	public static void main(String[] args) {
		for(int i=1;i<=5;i++)
		{
			for(int j =1;j<=i;j++)
			{
				System.out.print((char)(j+96)+" ");
			}
			System.out.println();
		}
	}
}
