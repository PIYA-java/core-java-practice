package constructor;

public class two {

	public static void main(String[] args) {
		book b1=new book();
		book b2=new book("Python");
		book b3=new book("C++",700);
		
		System.out.println(b1.name+" "+b1.price);
		System.out.println(b2.name+" "+b2.price);
		System.out.println(b3.name+" "+b3.price);

	}

}
class book
{
	String name;
	int price;
	book()
	{
		name="Java";
		price=500;
	}
	book(String n)
	{
		name=n;
		price=600;
	}
	book(String n,int p)
	{
		name=n;
		price=p;
	}
}
