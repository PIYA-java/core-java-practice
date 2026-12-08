package constructor;

public class first {

	public static void main(String[] args) {
		car c=new car("Honda",80000);
		car c2=new car("Toyota",1000000);
		System.out.println(c.brand+" "+c.price);
		System.out.println(c2.brand+" "+c2.price);

	}

}
class car
{
	String brand;
	int price;
	car(String b,int p)
	{
		brand=b;
		price=p;
	}
}