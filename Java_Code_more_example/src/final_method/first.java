package final_method;

public class first {

	public static void main(String[] args) {
		child c=new child();
		c.display();

	}

}
class parent
{
final void display()
{
	System.out.println("parent display method");
}
}
class child extends parent
{
//	final void display()
//	{
//		System.out.println("we cannot override it because it final");
//	}
}