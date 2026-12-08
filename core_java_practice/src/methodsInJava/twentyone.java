package methodsInJava;

public class twentyone {

	public static void main(String[] args) {
		System.out.println(t.largest(50, 44));
	}

}
class t
{
	static int largest(int a,int b)
	{
		if(a>b)
			return a;
		else 
			return b;
	}
}