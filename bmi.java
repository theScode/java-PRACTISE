import java.util.Scanner;

class bmi
{
	public static void main(String args[])
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER WEIGHT(IN KGS)");
		double weight=sc.nextDouble();
		System.out.println("ENTER HEIGHT(IN CENTIMETRES)");
		double height=sc.nextDouble();
		double bmi=weight/(height*height);
		if(bmi<18.5)
			System.out.println("UNDERWEIGHT");
		else if((bmi>18.5)&&(bmi<24.9))
			System.out.println("NORMAL WEIGHT");
		else if((bmi>25.0)&&(bmi<29.9))
			System.out.println("OVERWEIGHT");
		else
			System.out.println("OBESITY");
	}
}