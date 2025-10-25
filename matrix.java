import java.util.Scanner;
class matrix
{
	int m,n;
	int [][]a;

	void input()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER ROWS");
		 m=sc.nextInt();
		System.out.println("ENTER COLUMNS");
		n=sc.nextInt();
		a=new int[m][n];
		System.out.println("ENTER THE ELEMENTS:");
		for(int i=0;i<m;i++)
			for(int j=0;j<n;j++)
				a[i][j]=sc.nextInt();	
				
	}

	void transpose()
	{
		System.out.println("TRANPOSE OF THE MATRIX IS:");
		for(int i=0;i<n;i++)
		{ 	
			for(int j=0;j<m;j++)
				System.out.print(a[j][i]+"\t");
			System.out.print("\n");
		}

		
	}	

	void display()
	{
		System.out.println("MATRIX IS:");
		for(int i=0;i<m;i++)
		{ 	
			for(int j=0;j<n;j++)
				System.out.print(a[i][j]+"\t");
			System.out.print("\n");
		}

	}
	
	
        public static void main(String args[])
	{
		matrix m=new matrix();
		m.input();
		m.display();
		m.transpose();

	}
}
