package final_method;

public class third {

	public static void main(String[] args) {
		sbi s=new sbi();
		s.rules();

	}

}
class bank
{
	final void rules()
	{
		System.out.println("bank rules cannot be changed");
	}
}
class sbi extends bank
{
//	final void rules()
//	{
//		 System.out.println("cannot override");
//	}
}