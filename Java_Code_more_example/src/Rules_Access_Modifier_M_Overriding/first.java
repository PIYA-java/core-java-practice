package Rules_Access_Modifier_M_Overriding;

public class first {

	public static void main(String[] args) {
		child c=new child();
		c.show();

	}

}
class parent
{
	public void show()
	{
		System.out.println("parent show");
	}
}
class child extends parent
{
	public void show()
	{
		System.out.println("child show");
	}
}