package mathutils;
public class Mathoperations
{
	public static int add(int a,int b)
	{
		return a+b;
	}
	public static int sub(int a,int b){
		return a-b;
	}
	public static int mult(int a,int b)
	{
		return a*b;
	}
	public static int div(int a,int b)
	{
		return a/b;
	}
	public static double pow(int base,int intexp)
	{
		return Math.pow(base,intexp);
	}
	public static int fact(int n)
	{
		if(n==1)
			return 1;
		else
			return n*fact(n-1);
		
	}
	public static boolean isprime(int n)
	{
		int count=0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
				count++;
		}
		if(count==2)
			return true;
		else
			return false;
	}
	public static int gcd(int a,int b)
	{
		if(a<b)
		{
			int temp=a;
			a=b;
			b=temp;
		}
		if(b==0)
			return a;
		else
			return gcd(b,a%b);
	}
	public static int lcm(int a,int b)
	{
		if(a<b)
		{
			int temp=a;
			a=b;
			b=temp;
		}
			return (a*b)/gcd(a,b);
		
	}

}