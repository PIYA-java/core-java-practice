package super_in_Java;

public class third {

	public static void main(String[] args) {
		car c=new car();
		c.display();
	}

}
class vehicle
{
	String color="white";
}
class car extends vehicle
{
	String color="black";
	void display()
	{
		System.out.println("car color :"+color);
		System.out.println("patent color :"+super.color);
	}
}