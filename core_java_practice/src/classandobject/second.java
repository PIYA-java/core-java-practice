package classandobject;

public class second {

	public static void main(String[] args) {
		car c=new car();
		c.color="red";
		c.price=9000000;
		c.display();

	}

}
class car
{
	String color;
	int price;
	void display()
	{
		System.out.println("Color ="+color);
		System.out.println("Price ="+price);
	}
}
