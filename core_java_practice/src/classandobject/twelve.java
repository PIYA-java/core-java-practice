package classandobject;

public class twelve {

	public static void main(String[] args) {
		rectangle rect=new rectangle();
		rect.length=10;
		rect.width=9;
		rect.area();

	}

}
class rectangle
{
	int length;
	int width;
	void area()
	{
		System.out.println("Area ="+(length*width));
	}
}