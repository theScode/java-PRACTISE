import java.util.Scanner;

class mult
{
	public static void main(String args[])
	{
		int mult=1;
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER no.");
		int n1=sc.nextInt();
		while(n1>0)
		{
			int a=n1%10;
			mult=mult*a;
			n1=n1/10;
		}
		System.out.println(mult);
	}

}