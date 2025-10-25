class triangle{

	public static void main(String args[])
	{
		int a=0,b=0,c=2;
		if ((a+b)>=c&&(b+c)>=a &&(a+c)>=b&&(a!=0&&b!=0&&c!=0))
			System.out.println("VALID TRIANGLE");
		else
			System.out.println("invalid triangle");
		
	}

}