package constructor;

public class six {

	public static void main(String[] args) {
		circle c=new circle(5);
		c.area();

	}

}
class circle
{
	double radius;
	circle (double r)
	{
		radius=r;
	}
	void area()
	{
		double result=3.14*radius*radius;
		System.out.println("Area :"+result);
	}
}