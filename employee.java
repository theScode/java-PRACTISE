class employee
{
	String name,dept;
	int id;
	int age;
	double salary;

	employee(String n,int id)
	{
		name=n;
		this.id=id;
	}
	employee(String n,int id,int age)
	{
		this(n,id);
		this.age=age;
	}
	employee(String n,int id,int age,String dep,double sal)
	{
		this(n,id,age);
		dept=dep;
		salary=sal;
	}

	employee(employee e)   
	{
		this.id=e.id;
		this.age=e.age;
		this.salary=e.salary;
		this.name=e.name;
		this.dept=e.dept;
	}
	void display()
	{
		System.out.println("name="+name);
		System.out.println("age="+age);
		System.out.println("department="+dept);
		System.out.println("id="+id);
		System.out.println("salary="+salary);
	}
	public static void main(String args[])
	{
		employee e1=new employee("jiya",2316570,20,"cs",230000);
		employee e2=new employee(e1);
		e1.display();
		e2.display();
	}
}