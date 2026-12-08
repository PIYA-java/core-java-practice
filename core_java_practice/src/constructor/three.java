package constructor;

public class three {

	public static void main(String[] args) {
		mobile m1=new mobile();
		mobile m2=new mobile("Apple",70000);
		
		System.out.println(m1.brand+" "+m1.price);
		System.out.println(m2.brand+" "+m2.price);
		

	}

}
class mobile
{
	String brand;
	int price;
	mobile()
	{
		brand="Samsung";
		price=50000;
	}
		mobile(String b,int p)
	{
		brand=b;
		price=p;
	}
}

