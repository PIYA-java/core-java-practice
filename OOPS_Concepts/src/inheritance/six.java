package inheritance;

public class six {

	public static void main(String[] args) {
		car1 c=new car1();		
		c.start();
		c.drive();
		bike b=new bike();
		b.start();
		b.ride();

	}

}
class vehicle1
{
	void start()
	{
		System.out.println("vechicle start");
	}
}
class car1 extends vehicle1
{
	void drive()
	{
		System.out.println("car drives");
	}
}
class bike extends vehicle1
{
	void ride()
	{
		System.out.println("bike rides");
	}
}