package methodsInJava;

public class twentyeight {

	public static void main(String[] args) {
		A1 a=new A1();
		a.table(5);

	}

}
class A1
{
	void table(int n)
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println("table ="+n*i);
		}
	}
}