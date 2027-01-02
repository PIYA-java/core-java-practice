package abstraction;

public class four {
	static void display(animal a)
	{
		a.sound();
	}


	public static void main(String[] args) {
	dog d=new dog();
	display(d);

	}

}
abstract class animal
{
	abstract void sound();
}
class dog extends animal
{
	void sound()
	{
		System.out.println("dog barks");
	}
}
