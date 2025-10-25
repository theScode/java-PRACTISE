import java.util.Scanner;
class arrayoperation
{
	int n;
	int a[],index=-1 ;

	void input()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n:");
		n=sc.nextInt();
		a=new int[n];
		System.out.println("enter elements:");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
			index++;
		}
		
	}
	
	void update(int num,int ind)
	{
		if(ind<=n)
		{
			a[ind]=n;
		}
		else
		{
			System.out.println("INDEX OUT OF BOUNDED");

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
		System.out.println("\nMAXIMUM VALUE= "+ maxi);
	}
	void min()
	{
		int mini=a[0];
		for(int i=0;i<n;i++)
		{
			if(a[i]<mini)
				mini=a[i];
		}
		System.out.println("\nMINIMUM VALUE= "+ mini);
	}
	
	void search(int key)
	{
		int ind=0;
		for(int i=0;i<n;i++)
		{
			if(a[i]==key)
				ind=i;
		}
		System.out.println("\nELEMENT FOUND AT INDEX: "+ ind);
	}
	void average()
	{
		int avg, sum=0;
		for(int i=0;i<n;i++)
		{
			sum=sum+a[i];
		}
		avg=sum/n;
		System.out.println("\nAVERAGE: "+ avg);
	}
	
	void reverse()
	{
		for(int i=0;i<n/2;i++)
		{
			int temp=a[i];
			a[i]=a[n-i-1];
			a[n-i-1]=temp;		
		}
	} 

	void display()
	{
		for(int i=0;i<=index;i++)
		{
			System.out.print(a[i]+"\t");
		}
		System.out.print("\n");
	}

	void insert(int num)
	{
		if(index<n-1)
		{
			a[index+1]=num;
			index++;
		}
		
		else
		{
			System.out.println("INDEX OUT OF BOUNDED");
		}
	}
	
	void delete(int ind)
	{
		if(ind<=n-1)
		{
			for(int i=ind;i<index;i++)
			{
				a[i]=a[i+1];
				
			}
			index--;
		}
		else
		{
			System.out.println("INDEX OUT OF BOUNDED");
		}

	
	}		
	void sort()
	{
		for(int i=0;i<n-1;i++)
			for(int j=i+1;j<n;j++)
				if(a[i]>a[j])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
	}

	public static void main(String args[])
	{
		arrayoperation a1=new arrayoperation();
		a1.input();
		a1.reverse();
		a1.display();
		a1.sort();
		a1.display();
		a1.insert(5);
		a1.display();
		a1.delete(1);
		a1.display();
		a1.insert(5);
		a1.display();
		a1.update(3,1);
		a1.display();
		
	}
}