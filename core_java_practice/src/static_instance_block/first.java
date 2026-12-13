package static_instance_block;

public class first {

	public static void main(String[] args) {
	student s=new student();
	s.display();
	}

}
class student
{
	static
	{
		System.out.println("static block executed");
	}
	void display()
	{
		System.out.println("students details");
	}
}