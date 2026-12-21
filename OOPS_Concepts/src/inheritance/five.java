package inheritance;

public class five {

	public static void main(String[] args) {
		dog2 d=new dog2();
		d.eat();
		d.bark();
		cat c=new cat();
		c.eat();
		c.meow();
		
	}

}
class animal2
{
	void eat()
	{
		System.out.println("animal eats");
	}
}
class dog2 extends animal2
{
	void bark()
	{
        System.out.println("dog barks");
}
}
class cat extends animal2
{
	void meow()
	{
		System.out.println("cat meows");
	}

}
