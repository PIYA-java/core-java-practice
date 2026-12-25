package Method_Overloading;

public class four {

	public static void main(String[] args) {
		shape s=new shape();
		s.draw();
		s=new rectangle();
		s.draw();

	}

}
class shape
{
	void draw()
	{
		System.out.println("drawing shape");
	}
}
class circle extends shape
{
	void draw()
	{
		System.out.println("drawing circle");
	}
}
class rectangle extends shape
{
	void draw()
	{
		System.out.println("drawing rectangle");
	}
}