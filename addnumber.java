import java.util.Arrays;
class adding 
{
	public static void addnumber(int[]a) 
	{
		for (int i=2;i<=a.length ;i++ );
		{
			for (int j=i++;j<=a.length;j++ );
			{
				System.out.print(a[i]+""+a[j]);
			}
		}
		System.out.print();
	}
	public static void main(String[]args)
		{
		int[]a={2,6,4,2,1};
		System.out.print(addnumber(a));
		}
}
