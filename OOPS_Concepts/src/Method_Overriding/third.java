package Method_Overriding;

public class third {

	public static void main(String[] args) {
		SBI s=new SBI();
		s.interest();

	}

}
class bank
{
	void interest()
	{
		System.out.println("banks gives interest");
	}
}
class SBI extends bank
{
	void interest()
	{
		System.out.println("SBI gives 7% interest");
	}
}