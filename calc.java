class calc
{
	static void maxlength(String ...args)
	{
		int index=0;
		int max=0;
		for(int i=0;i<args.length;i++)
		{
			if(max<(args[i].length()))
				max=args[i].length();
				index=i;
		}
		System.out.println("STRING WITH MAX LENGTH "+args[index]);
		

	}
	public static void main(String args[])
	{
		maxlength("heyy","jiyaaa","maa","doll","ehehheehehhe");
	}
}