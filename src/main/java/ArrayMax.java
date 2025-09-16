
public class ArrayMax {
	public static int arrayMaxElement(int a[])
	{
		int max=0;
		for(int i:a)
		{
			if(i>max)
			{
				max=i;
			}
		}
		return max;
	}
}
