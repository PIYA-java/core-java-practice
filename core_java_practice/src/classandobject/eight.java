package classandobject;

public class eight {

	public static void main(String[] args) {
		product p=new product();
		p.name="Pen";
		p.price=10;
		p.quantity=5;
		p.display();

	}

}
class product
{
	String name;
	int price;
	int quantity;
	void display()
	{
		System.out.println("Name ="+name);
		System.out.println("Price ="+price);
		System.out.println("Quantity ="+quantity);
	}
}
	
