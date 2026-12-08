package methodsInJava;

public class thirtyfive {

	public static void main(String[] args) {
		H1 h=new H1();
		System.out.println("Multiplication = "+h.mul(9,2));
	}

}
class H1
{
	int mul(int a,int b)
	{
		return a*b;
	}
}