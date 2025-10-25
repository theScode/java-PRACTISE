abstract class calculator
{
	abstract int calculate(int a,int b);
}

public class mainq64
{
	void printcalculation(calculator c)
		{
			System.out.println(c.calculate(2,4));
		}
	public static void main(String args[])
	{
		
		calculator c=new calculator()
		{
			int calculate(int a,int b)
			{
				return a+b;
			}
		};
		mainq64 m=new mainq64();
		m.printcalculation(c);
	}
}