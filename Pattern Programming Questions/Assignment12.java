package patterns;

public class Assignment12 {
	public static void main(String[] args) {
		int n=7,st=1;
		for(int i = 1;i<=n;i++)
		{
			for(int k=1;k<=st;k++)
			{
				System.out.print(k+" ");
			}
			if(i<=n/2)
			{
				st++;
			}
			else
			{
				st--;
			}
			System.out.println();
		}
	}
}
