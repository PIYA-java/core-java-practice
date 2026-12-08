package variablesInJava;

public class six {

	public static void main(String[] args) {
		
mobile m=new mobile();
m.display();
	}

}
class mobile
{
	String brand="Samsung";
	static String type="Android";
	void display()
	{
		int price=20000;
		System.out.println("Brand :"+brand);
		System.out.println("Type :"+type);
		System.out.println("Price :"+price);
	}
}