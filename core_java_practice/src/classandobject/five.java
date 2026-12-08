package classandobject;

public class five {

	public static void main(String[] args) {
		book b=new book();
		b.title="Java programming";
		b.price=900;
		b.display();

	}

}
class book
{
	String title;
	int price;
	void display()
	{
		System.out.println("Title ="+title);
		System.out.println("Price ="+price);
	}
}
