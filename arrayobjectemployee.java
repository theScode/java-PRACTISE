import java.util.*;
abstract class Employeeobj
{
	static int Id=0;
	String name,dept;
	int id;
	int age;
	double salary;
	
	abstract void calsal(Scanner sc);
	Employeeobj(String n,int age,String dep)
	{
		Id++;
		id=Id;
		this.age=age;
		dept=dep;
		name=n;
	}

	void search(String n)
	{
		if(name.equals(n))
		{
			System.out.println("\ndetails of this employee:\n");
			this.display();
		}
	}

	void display()
	{
		System.out.println();
		System.out.println("id="+id);
		System.out.println("name="+name);
		System.out.println("age="+age);
		System.out.println("department="+dept);
		System.out.println("salary="+salary);
	}
	double get_sal()
	{
		return salary;
	}

	void update(int ids)
	{
			if(id==ids)
			{
				salary=(0.1*salary);
				System.out.println("EMPLOYEE WITH ID "+id+" HAS UPDATED ITS SALARY to "+salary);
			}
			
	}

}

class regular extends Employeeobj
{
	int basic;
	regular(String n,int age,String dep)
	{
		super(n,age,dep);
	}

	void calsal(Scanner sc)
	{
		System.out.println("\nENTER BASIC SALARY OF "+name+":");
		basic=sc.nextInt();
		
		salary=basic+((12.5*basic)/100)+((15*basic)/100);
	}
}

class con extends Employeeobj
{
	int fixedpay,hours;
	con(String n,int age,String dep)
	{
		super(n,age,dep);
	}
	void calsal(Scanner sc)
	{
		System.out.println("\nENTER FIXED PAY AND HOURS OF "+name+":");
		fixedpay=sc.nextInt();
		hours=sc.nextInt();
		salary=fixedpay+((0.01*fixedpay)*hours);
	}
}

class mainc
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER NO. OF THE EMPLOYEE:");
		int n=sc.nextInt();
		Employeeobj [] e=new Employeeobj[n];
		for(int i=0;i<n;i++)
		{
			System.out.println("which type of employee?(r/c)");
			char type=sc.next().charAt(0);
			if(type=='r')
			{
					System.out.println("ENTER DETAILS OF THE  regular EMPLOYEE:");
			String name=sc.next();
			int age=sc.nextInt();
			String dept=sc.next();
			e[i]=new regular(name,age,dept);
			}
			else
			{
				System.out.println("ENTER DETAILS OF THE con. EMPLOYEE:");
			String name=sc.next();
			int age=sc.nextInt();
			String dept=sc.next();
			e[i]=new con(name,age,dept);

			}

		}
	
		System.out.println("**DISPLAYING EMPLOYEE DETAILS**:");
		for(int i=0;i<n;i++)
		{		
				e[i].calsal(sc);
				e[i].display();	
				System.out.println();
				System.out.println();
		}
		
		for(int i=0;i<n;i++)
		{		e[i].search("jiya");	
				System.out.println();
		}
		double max=0;	
		for(int i=0;i<n;i++)
		{		double sal=e[i].get_sal();
				if(sal>max)
					max=sal;
		}	
		System.out.println("\nEMPLOYEE WITH MAX SALARY:"+max);

		double min=e[0].get_sal();	
		for(int i=0;i<n;i++)
		{		double sal=e[i].get_sal();
				if(sal<min)
					min=sal;
		}	
		System.out.println("\nEMPLOYEE WITH MIN SALARY:"+min);
		

		System.out.println("ENTER THE EMP.ID WHOSE SALARY YOU WANT TO  UPDATE");
		int ids=sc.nextInt();
		for(int i=0;i<n;i++)
			e[i].update(ids);
	}
}