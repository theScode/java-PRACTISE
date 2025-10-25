import java.util.Scanner;

class mid
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER no's");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int temp=0;
		while(a<b)
		{
			if(a>b)
			{
				a--;
				b++;
			}
			else
			{
				temp=a;
				a=b;
				b=temp;
			}
		}
		if(a==b)
			System.out.println("mid number= "+a);
		else
			System.out.println("no mid number");

	}
}