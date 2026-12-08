package methodsInJava;

public class thirtyfour {

	public static void main(String[] args) {
		G1 g=new G1();
		System.out.println("Subtraction = "+g.sub(49,29));
	}

}
class G1
{
	int sub(int a,int b)
	{
		return a-b;
	}
}