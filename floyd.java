import java.util.Scanner;
class floyd
{
	public static void main(String args[])
	{
		int count=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER no of rows");
		int n=sc.nextInt();
		int num=2;
		for(int i=1;i<=n;i++)
		{
			int j=1;
			while(j<=i)
			{
				count=0;
				for(int k=1;k<=num;k++)
				{
					if(num%k==0)
						count=count+1;
					if(count>2) 
						break;
				
					
				}
				if(count==2)
				{
						
					System.out.print(num+" ");
					j++;	
				}
				num++;				
			}
			System.out.print("\n");
		}

	}
}