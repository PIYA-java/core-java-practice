package classandobject;

public class third {

	public static void main(String[] args) {
		mobile m= new mobile();
		m.brand="Samsung";
		m.price=90000;
		m.display();

	}

}
class mobile
{
	String brand;
	int price;
	void display()
	{
		System.out.println("Brand ="+brand);
		System.out.println("Price ="+price);
	}
}

