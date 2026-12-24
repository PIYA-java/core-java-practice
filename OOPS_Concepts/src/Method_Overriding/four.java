package Method_Overriding;

public class four {

	public static void main(String[] args) {
		manager m=new manager();
		m.salary();

	}

}
class employee
{
	void salary()
	{
		System.out.println("employee salary");
	}
}
class manager extends employee
{
	void salary()
	{
		System.out.println("manager salary =50000");
	}
}