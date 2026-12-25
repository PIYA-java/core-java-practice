package Method_Overloading;

public class first {

	public static void main(String[] args) {
		animal a=new dog();
		a.sound();

	}

}
class animal
{
	void sound()
	{
		System.out.println("animal sound");
	}
}
class dog extends animal
{
	void sound()
	{
		System.out.println("Dog barks");
	}
}