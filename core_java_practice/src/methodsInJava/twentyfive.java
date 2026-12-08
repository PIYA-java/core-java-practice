package methodsInJava;

public class twentyfive {

	public static void main(String[] args) {
		x X=new x();
		X.printEven();

	}

}
class x
{
	void printEven()
	{
		for(int i=1;i<=10;i++)
		{
			if(i%2==0)
				System.out.println(i);
		}
	}
}