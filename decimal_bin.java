class conv
{
	int bin,dec;
	conv()
	{
		bin=1010;
		dec=10;
	}
	public int dtob()
	{
		int b,total=0;
		int base=1;
		while(dec!=0)
	{
		b=(int)dec%2;
		total+=base*b;
		dec=dec/2;
		base*=10;
	}
		return total;
	}
	public int btod()
	{
		int b,total=0;
		int base=1;
		while(bin!=0)
	{
		b=(int)bin%2;
		total+=base*b;
		bin=bin/10;
		base*=2;
	}
		return total;
	}
}

class decimal_bin
{
	int d,b;
	conv c1=new conv();
	 d=c1.btod();
	 b=c1.dtob();
	System.out.print(d);
	System.out.print(b);

}