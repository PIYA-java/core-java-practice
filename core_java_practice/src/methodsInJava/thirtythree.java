package methodsInJava;

public class thirtythree {

	public static void main(String[] args) {
		F1 f=new F1();
		System.out.println("Addition = "+f.add(49,29));
	}

}
class F1
{
	int add(int a,int b)
	{
		return a+b;
	}
}