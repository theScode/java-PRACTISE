class student
{
	int roll;
	String name;
	char batch;
	public void set_roll(int a)
	{
		roll=a;
	}
	public void set_name(String name)
	{
		this.name=name;
	}
	public void set_batch(char a)
	{
		batch=a;
	}
	
	public void display()
	{
		System.out.println("ROLL = "+roll+" BATCH= "+batch+" NAME= "+name);
	}
}

class students
{
	public static void main(String args[])
	{
		student s=new student();
		student s1=new student();
		s.set_roll(10);
		s.set_batch('C');
		s.set_name("JIYA");
		s.display();
	}
}