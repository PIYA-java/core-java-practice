package static_instance_block;

public class third {

	public static void main(String[] args) {
		employee e1=new employee();
		employee e2=new employee();

	}

}
class employee
{
	{
		System.out.println("instance block executed");
	}
	employee()
	{
		System.out.println("constructor executed");
	}
}