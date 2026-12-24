package Method_Overriding;

public class second {

	public static void main(String[] args) {
		
car c=new car();
c.start();
	}

}
class vehicle
{
	void start()
	{
		System.out.println("vehicle starts");
	}
}
class car extends vehicle
{
	void start()
	{
		System.out.println("car starts with key");
	}
}