package inheritance;

public class second {

	public static void main(String[] args) {
		manager m=new manager();
		m.work();
		m.manager();

	}

}
class employee
{
	void work()
	{
		System.out.println("Employee is working");
	}
}
class manager extends employee
{
	void manager()
	{
		System.out.println("manager manages teams");
	}
}