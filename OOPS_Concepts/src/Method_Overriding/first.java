package Method_Overriding;

public class first {

	public static void main(String[] args) {
		dog d=new dog();
		d.sound();

	}

}
class animal
{
	void sound()
	{
		System.out.println("Animal makes sound");
	}

}
class dog extends animal
{
	void sound()
	{
		System.out.println("Dog barks");
	}
}