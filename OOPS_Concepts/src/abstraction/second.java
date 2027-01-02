package abstraction;

public class second {

	public static void main(String[] args) {
		sbi s=new sbi();
		s.bankname();
		s.rateofinterest();

	}

}
abstract class bank
{
	abstract void rateofinterest();
	
	void bankname()
	{
		System.out.println("this is  a bank");
	}
}
class sbi extends bank
{
	void rateofinterest()
	{
		System.out.println("sbi interest rate = 7%");
	}
}