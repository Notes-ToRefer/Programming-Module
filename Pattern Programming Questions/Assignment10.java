
package patterns;

public class Assignment10
{

	public static void main(String[] args) {
		int n=7,st=1,sp=n/2;
		for(int i = 1;i<=n;i++)
		{
			for(int j = 1;j<=sp;j++)
			{
				System.out.print("  ");
			}
			for(int k =1;k<=st;k++)
			{
				if(i%2==0) {
				System.out.print((char)(k+96)+" ");
				}
				else
				{
					System.out.print(k+" ");
				}
			}
			if(i<=n/2)
			{
				st=st+2;
				sp--;
			}
			else
			{
				st=st-2;
				sp++;
			}
			System.out.println();
		}
	}
}
