package super_in_Java;

public class five {

	public static void main(String[] args) {
		SBI s=new SBI();
		s.loan();

	}

}
class bank
{
	void loan()
	{
		System.out.println("bank provides loan");
	}
}
class SBI extends bank
{
	void loan()
	{
	super.loan();
	System.out.println("SBI provides home loan");
	}
}