package Method_Overloading;

public class second {

	public static void main(String[] args) {
		a A;
		A=new d();
		A.sound();
		A=new cat();
		A.sound();

	}

}
class a
{
	void sound()
	{
		System.out.println("animal sound");
	}
}
class d extends a
{
	void sound()
	{
		System.out.println("Dog barks");
	}
}
class cat extends a
{
	void sound()
	{
		System.out.println("Cat meows");
	}
}