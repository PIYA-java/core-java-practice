package abstraction;

public class five {
	static void show(shape s)
	{
		s.draw();
	}


	public static void main(String[] args) {
		circle c=new circle();
		show(c);

	}

}
abstract class shape
{
	abstract void draw();
}
class circle extends shape
{
	void draw()
	{
		System.out.println("drawing circle");
	}
}
