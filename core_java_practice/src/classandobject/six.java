package classandobject;

public class six {

	public static void main(String[] args) {
		laptop l=new laptop();
		l.brand="Dell";
		l.RAM=8;
		l.display();

	}

}
class laptop
{
	String brand;
	int RAM;
	void display()
	{
		System.out.println("Brand ="+brand);
		System.out.println("RAM ="+RAM+"GB");
	}
}

	
