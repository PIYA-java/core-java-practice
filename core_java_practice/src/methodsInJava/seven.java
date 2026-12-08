package methodsInJava;

public class seven {

	public static void main(String[] args) {
		System.out.println(e.factory(5));

	}

}
class e
{
	static int factory(int n)
	{
		int fact=1;
		for(int i=1;i<=n;i++)
		{
			fact=fact*i;
		}
		return fact;
	}
}