import java.util.Scanner;
import java.lang.Math;
class calc
{
	double p, r ,t ;
	calc()
	{
		p=5.0;
		r=4.0;
		t=3.0;	
	}
	public double si()
	{
		return (p*r*t)/100;
	}
	public double ci()
	{	
		return (p*Math.pow((1+(r/100)),t))-p;
	}

}
class conversion
{
	public static void main(String args[])
	{
		calc c1=new calc();
		double s=c1.si();
		System.out.println("SIMPLE INTEREST: "+s);
		double c= c1.ci();
		System.out.println("COMPOUND INTEREST "+c);
	}
}