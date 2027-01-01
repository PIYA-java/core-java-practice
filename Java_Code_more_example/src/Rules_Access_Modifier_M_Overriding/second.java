package Rules_Access_Modifier_M_Overriding;

public class second {

	public static void main(String[] args) {
		child1 c=new child1();
		c.display();

	}

}
class parent1
{
	protected void display()
	{
		System.out.println("parent display");
	}
}
class child1 extends parent1
{
	public void display()
	{
		System.out.println("child display");
	}
}