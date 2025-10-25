class ab
{
	int a,b;
	ab()
	{
		a=7;b=2;
	}
	
	void heyy()
	{
		System.out.println("HEYYYY");
	}
	void hello()
	{
		System.out.println("HELLO");
	}
}

class demo
{
	int c;
	demo()
	{
		c=10;
	}
	void heyy()
	{
		System.out.println("HEYYYY DEmo");
	}
}

class q50
{
	static void fun()
		{
			
			System.out.println("\n This is A: "+a);
		}
	public static void main(String args[])
	{
		ab obj=new ab();
		fun();
	}
}