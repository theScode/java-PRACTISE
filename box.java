class box
{
	int h,w,d;
	public void set_para(int height,int width,int depth)
	{
		h=height;
		w=width;
		d=depth;
	}
	public int get_h()
	{
		return h;
	}
        public int get_w()
	{
		return w;
	}
	public int get_d()
	{
		return d;
	}
	public int volume()
	{	
		return h*w*d;
	}
}

class boxx
{
	public static void main(String args[])
	{
		box b1 = new box();
		b1.set_para(10,23,2);
		int vol=b1.volume();
		System.out.println("VOLUME="+ vol);
		int height=b1.get_h();
		System.out.println(height);
	}
}