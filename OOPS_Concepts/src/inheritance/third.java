package inheritance;

public class third {

	public static void main(String[] args) {
		puppy p=new puppy();
		p.eat();
		p.bark();
		p.play();

	}

}
class animal1
{
	void eat()
	{
		System.out.println("animal eats");
	}
}
class dog1 extends animal1
{
	void bark()
	{
        System.out.println("dog barks");
}
}
class puppy extends dog
{
	void play()
	{
		System.out.println("puppy plays");
	}
}