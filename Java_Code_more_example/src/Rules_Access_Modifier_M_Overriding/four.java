package Rules_Access_Modifier_M_Overriding;

public class four {

	public static void main(String[] args) {
		child c=new child();
		c.show();

	}

}
class parent3
{
	private void show()
	{
		System.out.println("parent show");
	}
}
class child3 extends parent3
{
	void show()//treat as different method because private is accesible only that class not out side class
	{
		System.out.println("child show");
	}
}
