package abstraction;

public class third {

	public static void main(String[] args) {
		car c=new car();
		c.start();
		c.fuel();

	}

}
abstract class vehicle
{
	abstract void start();
	
	void fuel()
	{
		System.out.println("vehicle need fuel");
	}
}
class car extends vehicle
{
	void start()
	{
		System.out.println("car start with a key");
	}
}