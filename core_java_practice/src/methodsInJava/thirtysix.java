package methodsInJava;

public class thirtysix {

	public static void main(String[] args) {
		I1 i=new I1();
		System.out.println("Factorial ="+i.factorial(5));

	}

}
class I1
{
	int factorial(int n)
	{
		int fact=1;
		for(int i=1;i<=n;i++)
		{
			fact=fact*i;
		}
		return fact;
	}
}