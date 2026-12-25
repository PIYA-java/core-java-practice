package Method_Overloading;

public class third {

	public static void main(String[] args) {
		bank b;
		b=new sbi();
		b.rateofinterest();
		b=new hdfc();
		b.rateofinterest();

	}

}
class bank
{
	void rateofinterest()
	{
	System.out.println("bank interest");	
	}
}
class sbi extends bank
{
	void rateofinterest()
	{
		System.out.println("sbi interest 7%");
	}
}
class hdfc extends bank
{
	void rateofinterest()
	{
		System.out.println("hdfc interest 8%");
	}
}