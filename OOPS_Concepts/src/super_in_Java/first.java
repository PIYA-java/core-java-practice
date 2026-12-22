package super_in_Java;

public class first {

	public static void main(String[] args) {
		child c=new child();
		c.show();

	}

}
class parent
{
	int number=10;
}
class child extends parent
{
	int number=20;
	void show()
	{
		System.out.println(number);
		System.out.println(super.number);
	}
}