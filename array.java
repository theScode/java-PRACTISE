import java.util.Scanner;
class arrayoperation
{
	int n;
	int a[],index ;

	arrayoperation()
	{
		n=3;
		a[0]=1;
		a[1]=2;
		a[2]=3;
	}
	void reverse()
	{
		for(int i=0;i<n/2;i++)
		{
			int temp=a[i];
			a[i]=a[n-1-i];
			a[n-1-i]=temp;
		}
	}
	void input()
	{
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
	}
	void max()
	{
		int maxi=a[0];
		for(int i=0;i<n;i++)
		{
			if(a[i]>maxi)
				maxi=a[i];
		}
		System.out.println("MAXIMUM VALUE= "+ maxi);
	}
	void min()
	{
		int mini=a[0];
		for(int i=0;i<n;i++)
		{
			if(a[i]<mini)
				mini=a[i];
		}
		System.out.println("MINIMUM VALUE= "+ mini);
	}
	
	void search(int key)
	{
		int index=0;
		for(int i=0;i<n;i++)
		{
			if(a[i]==key)
				index=i;
		}
		System.out.println("ELEMENT FOUND AT INDEX: "+ index);
	}
	void average()
	{
		int avg, sum=0;
		for(int i=0;i<n;i++)
		{
			sum=sum+a[i];
		}
		avg=sum/n;
		System.out.println("AVERAGE: "+ avg);
	}
	void display()
	{
		for(int i=0;i<n;i++)
		{
			System.out.print(a[i]+"\t");
		}
	}
	public static void main(String args[])
	{
		arrayoperation a1=new arrayoperation();
		a1.input();
		a1.search(2);
		a1.reverse();
	}
}