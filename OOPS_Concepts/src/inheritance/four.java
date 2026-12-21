package inheritance;

public class four {

	public static void main(String[] args) {
		sportscar sp=new sportscar();
		sp.start();
		sp.drive();
		sp.race();

	}

}
class vehicle
{
	void start()
	{
		System.out.println("vechicle start");
	}
}
class car extends vehicle
{
	void drive()
	{
		System.out.println("car drives");
	}
}
class sportscar extends car
{
	void race()
	{
		System.out.println("sports car races");
	}
}