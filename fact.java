import java.util.Scanner;
class recursion
{
	public int fact(int n)
	{
		if(n==1)
			return 1;
		else

			return n*fact(n-1);
	}
}

class fact
{
	public static void main(String args[])
	{
		int result;
		recursion r1=new recursion();
		Scanner sc=new Scanner(System.in);	
		System.out.println("ENTER NO. TO FIND FACTORIAL: ");
		int in=sc.nextInt();
		result=r1.fact(in);
		System.out.println("FACTORIAL: "+result);
	}
}