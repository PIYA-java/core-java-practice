package super_in_Java;

public class seven {

	public static void main(String[] args) {
		manager m=new manager();

	}

}
class employee1
{
	employee1()
	{
		System.out.println("employee constructor");
	}
}
class manager extends employee1
{
	manager()
	{
	super();
	System.out.println("manager constructor");
	
}
}