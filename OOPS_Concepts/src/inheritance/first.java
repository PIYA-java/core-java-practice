package inheritance;

public class first {

	public static void main(String[] args) {
		dog d=new dog();
		d.eat();
		d.bark();

	}

}
class animal
{
	void eat()
	{
		System.out.println("Animal eats");
	}
}
class dog extends animal
{
	void bark()
	{
		System.out.println("Dog barks");
	}
}