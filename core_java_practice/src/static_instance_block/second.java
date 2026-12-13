package static_instance_block;

public class second {

	public static void main(String[] args) {
		bank b1=new bank();
		b1.display();
		bank b2=new bank();
		b2.display();
	}

}
class bank
{
	static int interest_Rate;
	static
	{
		interest_Rate=7;
		System.out.println("bank static block executed");
	}
	void display()
	{
		System.out.println("interst rate="+interest_Rate+"%");
	}
	
}