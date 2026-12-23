package polymorphism;

public class third {

	public static void main(String[] args) {
		area a=new area();
		a.area(5);
		a.area(10, 20);
		a.area(7.5);

	}

}
class area
{
	void area(int side)
	{
		System.out.println("Square ="+(side*side));
	}
	void area(int length,int breadth)
	{
		System.out.println("Rectangle ="+(length*breadth));
	}
	void area(double radius)
	{
		System.out.println("Circle ="+3.14*radius*radius);
	}
}