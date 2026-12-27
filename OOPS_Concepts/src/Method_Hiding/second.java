package Method_Hiding;

public class second {

	public static void main(String[] args) {
		person p=new person();
		p.work();
		teacher t=new teacher();
		t.work();
	}

}
class person
{
	static void work()
	{
		System.out.println("person can do different work");
	}
}
class teacher extends person
{
	static void work()
	{
		System.out.println("teacher teaches students");
	}
}