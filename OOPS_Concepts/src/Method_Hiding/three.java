package Method_Hiding;

public class three {

	public static void main(String[] args) {
		animal a=new puppy();
		a.sound();
		dog d=new dog();
		d.sound();
		puppy p=new puppy();
		p.sound();

	}

}
class animal
{
	static void sound()
	{
		System.out.println("animal makes sound");
	}
}
class dog extends animal
{
	static void sound()
	{
		System.out.println("dog barks");
	}
}
class puppy extends dog
{
	static void sound()
	{
		System.out.println("puppu make a small sound");
	}
}