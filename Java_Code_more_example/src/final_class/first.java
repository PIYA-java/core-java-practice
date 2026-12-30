package final_class;

public class first {

	public static void main(String[] args) {
		parent p=new parent();
		p.display();

	}

}
final class parent
{
	void display()
	{
		System.out.println("parent method");
	}
}
//class childs extends parent
//{
//	//cannot extends final class
//}