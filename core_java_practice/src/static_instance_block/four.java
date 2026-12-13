package static_instance_block;

public class four {

	public static void main(String[] args) {
		mobile m=new mobile();
		m.call();
		mobile m2=new mobile();
		m2.call();

	}

}
class mobile
{
	{
		System.out.println("mobile object is created");
	}
	mobile()
	{
		System.out.println("mobile constructor executed");
	}
	void call()
	{
		System.out.println("calling....");
	}
}