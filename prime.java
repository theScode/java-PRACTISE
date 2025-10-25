import java.util.Scanner;
class prime
{
	public static void main(String args[])
	{
		int count=0;
		int sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER no's");
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		System.out.println("PRIME NO'S ARE: ");
		for(int i=n1;i<n2;i++)
		{
			count=0;
			for(int j=1;j<=i;j++)
			{
				if(i%j==0)
					count=count+1;
			}
			if(count==2)
				{
				System.out.println(i);
				sum=sum+i;
			}
		}
		System.out.println("sum= "+sum);
	}

}
