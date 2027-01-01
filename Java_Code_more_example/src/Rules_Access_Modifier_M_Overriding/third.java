package Rules_Access_Modifier_M_Overriding;

public class third {

	public static void main(String[] args) {
		child2 c=new child2();
		c.show();

	}

}
class parent2
{
	void show()//default access modifier
	{
		System.out.println("parent show");
	}
}
class child2 extends parent2
{
	protected void show()//defauld,protected,public
	{
		System.out.println("child show");
	}
}