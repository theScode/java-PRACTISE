import java.util.Scanner;
class bill
{
	static double total;
	public static void main(String args[])
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER PRICES OF 3 PRODUCTS");
		double p1=sc.nextDouble();
		double p2=sc.nextDouble();
		double p3=sc.nextDouble();
		double sum=p1+p2+p3;
		if(sum>500)
			total=sum-((20*sum)/100);
		else if((100<sum)&&(sum<500))
			total=sum-((10*sum)/100);
		else if(sum<100)
			total=sum;

		System.out.println("TOTAL BILL: "+total);
		
			
	} 
}