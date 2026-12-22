package super_in_Java;

public class four {

	public static void main(String[] args) {
		child2 c=new child2();
		c.display();

	}

}
class parent2
{
	void display()
	{
		System.out.println("parent display()");
	}
}
class child2 extends parent2
{
	void display()
	{
		super.display();
		System.out.println("child display ()");
	}
}